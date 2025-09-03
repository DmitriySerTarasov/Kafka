package com.example.Kafka;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CreditResponseListener {
    @Autowired
    private CreditApplicationRepository repository;

    @RabbitListener(quees = "credit-responses")
    public void handleResponse(CreditResponse response) {
        CreditApplication application =
                repository.findById(response.getApplicationId()).orElseThrow();
        application.setStatus(response.getStatus());
        repository.save(application);
    }
}
