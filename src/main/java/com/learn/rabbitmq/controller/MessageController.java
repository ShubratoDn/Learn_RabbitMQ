package com.learn.rabbitmq.controller;

import com.learn.rabbitmq.Publisher.RabbitMQProducer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
@Slf4j
public class MessageController {

    private final  RabbitMQProducer rabbitMQProducer;

    //http:localhost:8080/api/v1/publish?message=hello
    @GetMapping("/publish")
    public ResponseEntity<?> sendMessage(@RequestParam (required = false, value = "message") String message){
        if(message==null){
            message="Fallback to default message";
        }

        log.info("Sending message: {}", message);

        rabbitMQProducer.sendMessage(message);
        return ResponseEntity.ok("Message sent successfully to RabbitMQ");
    }

}
