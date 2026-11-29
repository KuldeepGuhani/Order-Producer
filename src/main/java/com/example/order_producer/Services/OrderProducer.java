package com.example.order_producer.Services;

import com.example.order_producer.Configs.RabbitMQConfig;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderProducer {

    private final RabbitTemplate rabbitTemplate;

    public OrderProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }
    public void sendOrder(String order) {

        rabbitTemplate.convertAndSend(
                RabbitMQConfig.Queue_Name,
                order
        );

        System.out.println("Published: " + order);

    }
}
