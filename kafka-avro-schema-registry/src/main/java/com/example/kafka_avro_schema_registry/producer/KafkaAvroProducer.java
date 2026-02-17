package com.example.kafka_avro_schema_registry.producer;

import com.example.kafka_avro_schema_registry.dto.OrderCreatedEvent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaAvroProducer {
    @Value("${topic.name}")
    private String topicName;

    @Autowired
    KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;

    public void sendOrderCreatedEvent(OrderCreatedEvent orderCreatedEvent) {
        kafkaTemplate.send(topicName, orderCreatedEvent);
    }
}
