package com.example.RestControllerForKafkaMessage;

import com.example.services.Producer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RestControllerForKafkaMessage {

    @Autowired
    Producer producer;

    @GetMapping("/produceMessage")
    public String getMessageFromClient(@RequestParam String message){
        producer.sendMessageToTopic(message);
        return "Message sent: " + message;
    }
    @GetMapping("/")
    public String home() {
        return "Kafka Spring Boot app is running!";
    }
}
