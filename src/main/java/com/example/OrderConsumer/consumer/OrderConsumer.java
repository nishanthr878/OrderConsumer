package com.example.OrderConsumer.consumer;

import com.example.OrderConsumer.model.Order;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {
    @KafkaListener(topics = "orders.v1", groupId = "order-service-group")
    public void consume(Order order) {
        System.out.println("Recieved Order" + order);
    }
}
