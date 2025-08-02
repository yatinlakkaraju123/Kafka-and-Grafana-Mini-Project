package com.example.kafka.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import dto.EventPayload;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;

@Service
@Slf4j
public class ConsumerController {

    private final ObjectMapper objectMapper = new ObjectMapper();
    private final MeterRegistry registry;
    private final ConcurrentHashMap<String, Counter> eventCounters = new ConcurrentHashMap<>();
    public ConsumerController(MeterRegistry registry) {
       this.registry = registry;
    }

    @KafkaListener(topics = "testy", groupId = "metrics-consumer-group")
    public void listen(String eventData) {
        try{
            EventPayload payload = objectMapper.readValue(eventData, EventPayload.class);
            log.info("received payload:{}",payload);
            String type = payload.getEventType().toLowerCase();
            Counter counter = eventCounters.computeIfAbsent(type,t ->
                            Counter.builder("kafka_events_type_total")
                                    .description("Events received by type")
                                    .tag("event_type",t)
                                    .register(registry)
                    );
            counter.increment();
        } catch (Exception e) {
                log.error("kafka consumer error:",e);
        }
    }
}
