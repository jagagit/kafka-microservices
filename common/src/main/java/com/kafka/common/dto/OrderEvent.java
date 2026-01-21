package com.kafka.common.dto;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class OrderEvent {
    private String message;
    private String status;
    private OrderRequest orderRequest;
}
