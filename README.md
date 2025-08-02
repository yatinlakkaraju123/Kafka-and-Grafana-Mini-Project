# 📊 Kafka-Prometheus-Grafana Event Monitoring System

## 🧩 Overview

This project demonstrates a basic end-to-end event monitoring pipeline using:

- **Apache Kafka** for event streaming
- **Spring Boot** (Producer + Consumer)
- **Micrometer + Prometheus** for metrics instrumentation
- **Grafana** for real-time visualization
- **React** frontend with event triggers

> Events triggered via UI buttons are tracked, counted, and visualized using a fully functional metrics stack.

---

## 🚀 Tech Stack

- 🟨 Spring Boot (Java)
- 🟦 React (Frontend)
- 🟩 Apache Kafka
- 🟧 Micrometer (Metrics)
- 🟥 Prometheus
- 🟫 Grafana
- 🐧 Ubuntu VM 

---

## 🛠️ Setup Details

- Kafka, Prometheus, and Grafana were installed **manually** on a local **Ubuntu VM**.
- Accessed and configured over **SSH** from host machine.
- Kafka topics and services were configured via CLI and `.yml` files.

---

## 💡 How it Works

1. User clicks one of two buttons in the React frontend.
2. A POST request sends an event name and payload to the Spring Boot producer.
3. Kafka Producer sends the event to the `testy` topic.
4. Kafka Consumer listens to this topic and increments a **Micrometer counter** with a dynamic `event_type` tag.
5. Spring Boot exposes metrics at `/actuator/prometheus`.
6. Prometheus scrapes this endpoint at regular intervals.
7. Grafana queries Prometheus and visualizes counts using PromQL.

---

## 📷 Sample Dashboard Screenshot 

<img width="1912" height="902" alt="image" src="https://github.com/user-attachments/assets/8c8c5641-89df-4a6a-8451-43b7d889cf51" />

React UI → Spring Boot Producer → Kafka → Spring Boot Consumer
→ Micrometer Counter → Prometheus Scrape → Grafana Dashboard
