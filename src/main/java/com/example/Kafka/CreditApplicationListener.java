package com.example.Kafka;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CreditApplicationListener {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    @KafkaListener(topics = "credit-applications")
    public void habdleApplication(CreditApplicationEvent event) {
        String status =(event.getAmount() / event.getTerm() <= event.getIncome() * 0.5) ? "одобрено" : "отказано";
        CreditResponse response = new CreditResponse(event.getId(), status);
        rabbitTemplate.convertAndSend("Credit-responses", response);
    }
}
