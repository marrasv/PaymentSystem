package com.sviridenkova.paymentsystem0.model;

public class CreditCardPayment implements Payment{
    @Override
    public void pay(double amount) {
        System.out.println("You have paid from credit card: "+ amount);
    }

    public CreditCardPayment() {
        System.out.println("Constructor Credit Card");
    }
}
