package com.sbkc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SBKafkaConsumerApplication {
    public static void main(String[] args) {
        ApplicationContext applicationContext = SpringApplication.run(SBKafkaConsumerApplication.class, args);
    }
}
