package com.practice.message_consumer.consumer;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class MessageConsumer {

    @KafkaListener(topics = "demo-messages",groupId = "message-group")
    public void consumeMessage(String message){
        log.info("Received Message : {}",message);
    }
}
