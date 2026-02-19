package com.sviridenkova.paymentsystem0.model;

public class BankTransferPayment implements Payment{
    @Override
    public void pay(double amount) {
        System.out.println("You have paid bank transfer: "+ amount);
    }

    public BankTransferPayment() {
        System.out.println("Constructor Bank Transfer");
    }
}
