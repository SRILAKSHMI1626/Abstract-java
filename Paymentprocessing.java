package com.Abstract;
import java.util.UUID;

abstract class Payment {

    // Abstract methods
    abstract void processPayment();

    abstract void validateTransaction();

    // Common concrete method
    void generateTransactionId() {
        String transactionId = UUID.randomUUID().toString();
        System.out.println("Generated transaction ID: " + transactionId);
    }
}

// Credit Card Payment
class CreditCardPayment extends Payment {

    String cardNumber;
    String expiryDate;
    String cvv;

    CreditCardPayment(String cardNumber, String expiryDate, String cvv) {
        this.cardNumber = cardNumber;
        this.expiryDate = expiryDate;
        this.cvv = cvv;
    }

    @Override
    void processPayment() {
        System.out.println("Processing credit card payment.");
    }

    @Override
    void validateTransaction() {
        System.out.println("Validating card number, expiry, and CVV.");
    }
}

// UPI Payment
class UPIPayment extends Payment {

    String upiId;
    String phoneNumber;

    UPIPayment(String upiId, String phoneNumber) {
        this.upiId = upiId;
        this.phoneNumber = phoneNumber;
    }

    @Override
    void processPayment() {
        System.out.println("Processing UPI payment.");
    }

    @Override
    void validateTransaction() {
        System.out.println("Validating UPI ID and phone number.");
    }
}

// PayPal Payment
class PayPalPayment extends Payment {

    String email;
    String authToken;

    PayPalPayment(String email, String authToken) {
        this.email = email;
        this.authToken = authToken;
    }

    @Override
    void processPayment() {
        System.out.println("Processing PayPal payment.");
    }

    @Override
    void validateTransaction() {
        System.out.println("Validating email and authentication token.");
    }
}

// Main class
public class Paymentprocessing {

    public static void main(String[] args) {

        Payment p1 = new CreditCardPayment(
            "1234567890123456", "12/25", "123"
        );

        Payment p2 = new UPIPayment(
            "user@upi", "1234567890"
        );

        Payment p3 = new PayPalPayment(
            "user@example.com", "abc123"
        );

        p1.processPayment();
        p1.validateTransaction();
        p1.generateTransactionId();

        System.out.println();

        p2.processPayment();
        p2.validateTransaction();
        p2.generateTransactionId();

        System.out.println();

        p3.processPayment();
        p3.validateTransaction();
        p3.generateTransactionId();
    }
}
