package com.ecommerce.service;

import com.ecommerce.config.RabbitMQConfig;
import com.ecommerce.model.Order;
import com.ecommerce.dto.OrderRequestDTO;
import com.ecommerce.exception.BusinessException;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final RabbitTemplate rabbitTemplate;

    public Order createOrder(OrderRequestDTO dto) {
        if (!userRepository.existsById(dto.getUserId())) {
            throw new BusinessException("Usuário não encontrado no sistema.");
        }

        Order order = new Order();
        order.setUserId(dto.getUserId());
        order.setProduct(dto.getProduct());
        order.setStatus("PROCESSANDO_ENTREGA");

        Order savedOrder = orderRepository.save(order);

        rabbitTemplate.convertAndSend(RabbitMQConfig.QUEUE_DELIVERY, savedOrder.getId().toString());

        return savedOrder;
    }
    public List<Order> findAllOrders() {
        return orderRepository.findAll();
    }
}