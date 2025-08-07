package com.sbkc.service;

import com.sbkc.model.Customer;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    String message;

    @KafkaListener(topics = "${topic.name}", groupId = "my-group")
    public void listener(@Payload Customer customer){
        message = customer.toString();
    }

    public String getMessage() {
        return message;
    }
}
