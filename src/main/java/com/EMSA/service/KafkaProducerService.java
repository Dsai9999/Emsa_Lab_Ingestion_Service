package com.EMSA.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.EMSA.dto.LabResultRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate,
                                ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    public void sendLabResult(LabResultRequest request) {
        try {
            String message = objectMapper.writeValueAsString(request);
            kafkaTemplate.send("lab-results", request.getPatientId(), message);
            System.out.println("Message Sent To Kafka: " + message);
        } catch (Exception e) {
            throw new RuntimeException("Error converting lab result to JSON", e);
        }
    }
}