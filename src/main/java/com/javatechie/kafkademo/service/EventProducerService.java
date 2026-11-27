package com.javatechie.kafkademo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class EventProducerService {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    public void publishEvent(String event) {
        kafkaTemplate.send("event-topic", event).whenComplete((result, error) -> {
            if (error != null) {
                System.err.println("Failed to publish event: " + error.getMessage());
                return;
            }
            System.out.println("Published event: topic=" + result.getRecordMetadata().topic() +
                    ", partition=" + result.getRecordMetadata().partition() +
                    ", offset=" + result.getRecordMetadata().offset());
        });
    }
}
