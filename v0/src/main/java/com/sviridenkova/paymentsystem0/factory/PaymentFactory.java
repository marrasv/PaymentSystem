package com.sviridenkova.paymentsystem0.factory;

import com.sviridenkova.paymentsystem0.PaymentType;
import com.sviridenkova.paymentsystem0.model.*;

public class PaymentFactory implements Payment {


    public static Payment of(PaymentType paymentType) {
        return switch (paymentType) {
            case CREDIT_CARD -> new CreditCardPayment();
            case PAYPAL -> new PayPalPayment();
            case BANK_TRANSFER -> new BankTransferPayment();
        };
    }

    @Override
    public void pay(double amount) {
        System.out.println("pay in Factory");
    }
}
