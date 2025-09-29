package com.example.services;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class Consumer {
    @KafkaListener(topics= "myTopic",groupId="myTopic1")
    public void listenMessageFromTopic(String message){
        System.out.println(message);
    }
}
