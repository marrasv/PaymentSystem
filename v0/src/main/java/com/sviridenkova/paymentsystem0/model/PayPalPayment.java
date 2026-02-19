package com.sviridenkova.paymentsystem0.model;

public class PayPalPayment implements Payment{
    @Override
    public void pay(double amount) {
        System.out.println("You have paid from PayPal: "+ amount);
    }

    public PayPalPayment() {
        System.out.println("Constructor PayPal");
    }
}
