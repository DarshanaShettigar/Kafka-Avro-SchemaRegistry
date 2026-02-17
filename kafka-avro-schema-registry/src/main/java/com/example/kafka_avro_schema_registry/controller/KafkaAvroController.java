package com.example.kafka_avro_schema_registry.controller;

import com.example.kafka_avro_schema_registry.dto.OrderCreatedEvent;
import com.example.kafka_avro_schema_registry.producer.KafkaAvroProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class KafkaAvroController {

    @Autowired
    private KafkaAvroProducer kafkaAvroProducer;

    @PostMapping("/createOrder")
    public String createOrder(@RequestBody OrderCreatedEvent orderCreatedEvent) {
        kafkaAvroProducer.sendOrderCreatedEvent(orderCreatedEvent);
        return "order created";
    }
}
