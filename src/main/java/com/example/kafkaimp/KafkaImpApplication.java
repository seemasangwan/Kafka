package com.example.kafkaimp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages="com.example")
public class KafkaImpApplication {

    public static void main(String[] args) {
        SpringApplication.run(KafkaImpApplication.class, args);
    }

}
