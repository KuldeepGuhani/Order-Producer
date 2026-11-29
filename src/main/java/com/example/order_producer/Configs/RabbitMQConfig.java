package com.example.order_producer.Configs;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    public static final String Queue_Name="order.producer.queue";

    @Bean
    public Queue orderQueue(){
        return new Queue(Queue_Name, true);
    }
}
