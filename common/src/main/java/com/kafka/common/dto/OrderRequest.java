package com.kafka.common.dto;

import java.math.BigDecimal;

public record OrderRequest(Integer orderId, String itemName, Integer quantity, BigDecimal price) {
}
