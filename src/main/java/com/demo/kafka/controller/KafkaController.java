package com.demo.kafka.controller;

import com.demo.kafka.service.KafkaProducerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/kafka")
public class KafkaController {

    private final KafkaProducerService producer;

    public KafkaController(KafkaProducerService producer) {
        this.producer = producer;
    }

    @PostMapping("/send")
    public String send(@RequestParam String msg) {
        System.out.println("Controller hit");
        producer.sendMessage(msg);
        return "Message sent to Kafka";
    }
}
