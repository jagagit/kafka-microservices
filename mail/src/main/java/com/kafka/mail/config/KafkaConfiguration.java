package com.kafka.mail.config;

import com.kafka.common.dto.OrderEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.listener.ContainerProperties;

@Configuration
public class KafkaConfiguration {

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, OrderEvent> kafkaContainerListener(ConsumerFactory<String, OrderEvent> consumerFactory) {
        ConcurrentKafkaListenerContainerFactory<String, OrderEvent> listenerContainerFactory =
                new ConcurrentKafkaListenerContainerFactory<>();

        listenerContainerFactory.setConsumerFactory(consumerFactory);
        listenerContainerFactory.getContainerProperties().setAckMode(ContainerProperties.AckMode.MANUAL);
        listenerContainerFactory.setBatchListener(false);// default also false
        return listenerContainerFactory;
    }
}
