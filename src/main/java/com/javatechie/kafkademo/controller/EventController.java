package com.javatechie.kafkademo.controller;

import com.javatechie.kafkademo.service.EventProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/event")
public class EventController {

    @Autowired
    private EventProducerService eventProducerService;

    @GetMapping("/{msg}")
    public ResponseEntity<String> publishEvent(@PathVariable String msg) {
        for (int i = 1; i <= 10000; i++) {
            eventProducerService.publishEvent(msg + "_" + i);
        }
        return ResponseEntity.ok("Event published successfully");
    }
}
