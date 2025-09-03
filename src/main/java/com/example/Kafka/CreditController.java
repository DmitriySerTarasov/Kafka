package com.example.Kafka;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/api/credit")
public class CreditController {
    @Autowired
    private KafkaTemplate<String, CreditApplicationEvent> kafkaTemplate;
    @Autowired
    private CreditApplicationrRepository repository;

    @PostMapping("/apply")
    public Long applyForCredit(@RequestBody CreditApplication application) {
        CreditApplication savedApplication = repository.save(application);
        CreditApplication event = new CreditApplicationEvent(savedApplication);
        KafkaTemplate.send("credit-applications", event);
        return saveApplication.getId();
    }

    @GetMapping("/status/{id}")
    public String getStatus(@PathVariable long id) {
        return repository.findById(id).orElseThrow().getStatus();
    }
}
