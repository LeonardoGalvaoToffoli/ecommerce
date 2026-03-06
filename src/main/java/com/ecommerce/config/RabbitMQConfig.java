package com.ecommerce.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String QUEUE_DELIVERY = "delivery.queue";

    @Bean
    public Queue deliveryQueue() {
        return new Queue(QUEUE_DELIVERY, true);
    }
}