package com.example.kafka_avro_schema_registry.consumer;

import com.example.kafka_avro_schema_registry.dto.OrderCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaAvroConsumer {
    @KafkaListener(topics = "${topic.name}")
    public void consumeOrder(OrderCreatedEvent orderCreatedEvent) {
        System.out.println("Received Order Created Event: " + orderCreatedEvent.toString());
    }
}
