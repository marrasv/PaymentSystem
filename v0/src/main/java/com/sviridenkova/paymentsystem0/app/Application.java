package com.sviridenkova.paymentsystem0.app;

import com.sviridenkova.paymentsystem0.PaymentType;
import com.sviridenkova.paymentsystem0.factory.PaymentFactory;
import com.sviridenkova.paymentsystem0.model.Payment;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите тип оплаты (1 - CREDIT_CARD, 2 - PAYPAL, 3 - BANK_TRANSFER): ");
        PaymentType type = switch (scanner.nextInt()) {
            case 1 -> PaymentType.CREDIT_CARD;
            case 2 -> PaymentType.PAYPAL;
            case 3 -> PaymentType.BANK_TRANSFER;
            default -> throw new IllegalStateException("Unexpected value: " + scanner.nextInt());
        };

        System.out.print("Введите сумму: ");
        double amount = scanner.nextDouble();
        scanner.close();

        Payment payment = PaymentFactory.of(type);
        payment.pay(amount);
    }
}
