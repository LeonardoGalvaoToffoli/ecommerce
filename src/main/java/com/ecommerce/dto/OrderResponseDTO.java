package com.ecommerce.dto;

import com.ecommerce.model.Order;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderResponseDTO {

    private Long id;
    private Long userId;
    private String product;
    private String status;

    public OrderResponseDTO(Order order) {
        this.id = order.getId();
        this.userId = order.getUserId();
        this.product = order.getProduct();
        this.status = order.getStatus();
    }
}