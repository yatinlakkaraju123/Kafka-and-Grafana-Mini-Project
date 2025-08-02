package com.example.kafka.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import dto.EventPayload;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.Producer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Properties;

@RestController
@RequestMapping("/producer")
@Slf4j
public class ProducerController {
    private static final String TOPIC_NAME = "testy";
    private static final String BOOTSTRAP_SERVERS = "192.168.19.128:9092";
    private final Producer<String, String> kafkaProducer;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ProducerController() {
        Properties props = new Properties();
        props.put("bootstrap.servers", BOOTSTRAP_SERVERS);
        props.put("key.serializer", "org.apache.kafka.common.serialization.StringSerializer");
        props.put("value.serializer", "org.apache.kafka.common.serialization.StringSerializer");
        this.kafkaProducer = new KafkaProducer<>(props);
    }


    @PostMapping("/event")
    public void sendEventToKafka(@RequestBody EventPayload eventData) {
        try{
            String json = objectMapper.writeValueAsString(eventData);
            ProducerRecord<String, String> record = new ProducerRecord<>(TOPIC_NAME, eventData.getEventType() , json);
            kafkaProducer.send(record, (metadata, exception) -> {
                if (exception != null) {
                    log.error("Error sending message to Kafka:" + exception.getMessage());
                } else {
                    log.info("Message sent to Kafka, offset: " + metadata.offset());
                }
            });

        } catch (Exception e) {
        log.error("error:",e);
        }

    }
}
