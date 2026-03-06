package com.ecommerce.listener;

import com.ecommerce.config.RabbitMQConfig;
import com.ecommerce.model.Order;
import com.ecommerce.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderDeliveryListener {

    private final OrderRepository orderRepository;

    @RabbitListener(queues = RabbitMQConfig.QUEUE_DELIVERY)
    public void processDelivery(String orderId) {
        Long id = Long.parseLong(orderId);

        Order order = orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        order.setStatus("ENTREGUE");
        orderRepository.save(order);

        System.out.println("Pedido " + id + " processado e entregue com sucesso!");
    }
}