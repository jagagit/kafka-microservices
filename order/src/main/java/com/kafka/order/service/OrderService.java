package com.kafka.order.service;

import com.kafka.common.dto.OrderEvent;
import com.kafka.common.dto.OrderRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.kafka.support.SendResult;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final NewTopic topic;

    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public void order(OrderRequest orderDto) {
        OrderEvent orderEvent = new OrderEvent();
        orderEvent.setOrderRequest(orderDto);
        orderEvent.setStatus("PENDING");
        orderEvent.setMessage("Order is pending");
        Message<OrderEvent> message = MessageBuilder
                .withPayload(orderEvent)
                .setHeader(KafkaHeaders.TOPIC, topic.name())
                .setHeader(KafkaHeaders.KEY, String.valueOf(orderDto.orderId()))
                .build();

        CompletableFuture<SendResult<String, OrderEvent>> future = kafkaTemplate.send(message);
        future.whenComplete((result, ex) ->
        {
            if (ex == null) {
                log.info("Message sent successfully ✅ Topic={}, Partition={}, Offset={}", result.getRecordMetadata().topic(), result.getRecordMetadata().partition(), result.getRecordMetadata().offset());
            } else {
                System.err.println("Failed to send message ❌");
                log.error(ex.getMessage(), ex);
            }
        });

    }
}
