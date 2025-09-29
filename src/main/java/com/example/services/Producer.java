package com.example.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
@Service
public class Producer {
    @Autowired
    KafkaTemplate<String, String> kafkaTemplate;
    public void sendMessageToTopic( String message){
        int num=(int) (Math.random()*5);
        kafkaTemplate.send("myTopic","key"+num,message);

    }
}
