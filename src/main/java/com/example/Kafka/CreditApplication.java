package com.example.Kafka;

public class CreditApplication {
    private Long id;
    private double amount;
    private int term;
    private double income;
    private double debt;
    private int creditScore;
    private String status = "в обработке";
}
class CreditApplicationEvent {
    private Long id;
    private double amount;
    private int term;
    private double income;
    private double debt;
    private int creditScore;
}
