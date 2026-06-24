package com.EMSA.controller;

import org.springframework.web.bind.annotation.*;

import com.EMSA.service.KafkaProducerService;
import com.EMSA.dto.LabResultRequest;

@RestController
@RequestMapping("/labs")
public class LabController {

    private final KafkaProducerService producerService;

    public LabController(KafkaProducerService producerService) {
        this.producerService = producerService;
    }

    @PostMapping
    public String receiveLabResult(@RequestBody LabResultRequest request) {

        producerService.sendLabResult(request);

        return "Lab Result Sent To Kafka";
    }
}