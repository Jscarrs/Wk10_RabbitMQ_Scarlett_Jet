package com.va.week10;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {
    private final MessageProducer messageProducer;

    public MessageController(MessageProducer messageProducer) {
        this.messageProducer = messageProducer;
    }

    @GetMapping("/sendName")
    public String sendName() {
        messageProducer.sendMessage("Scarlett");
        return "Message sent: Scarlett";
    }

    @GetMapping("/sendAge")
    public String sendAge() {
        messageProducer.sendMessage("21");
        return "Message sent: 21";
    }
}