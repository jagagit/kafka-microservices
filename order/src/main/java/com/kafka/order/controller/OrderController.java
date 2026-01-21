package com.kafka.order.controller;


import com.kafka.common.dto.OrderRequest;
import com.kafka.order.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class OrderController {
    public final OrderService order;

    @PostMapping("/order")
    public void order(@RequestBody OrderRequest orderRequest) {
        order.order(orderRequest);
    }
}
