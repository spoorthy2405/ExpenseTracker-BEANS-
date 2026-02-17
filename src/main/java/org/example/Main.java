package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(MySpringConfiguration.class);

        ExpenseTracker et = context.getBean(ExpenseTracker.class);

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Payment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. UPI");
        System.out.println("3. Debit Card");

        int choice = sc.nextInt();

        PaymentService ps;

        switch (choice) {
            case 1:
                ps = context.getBean(CreditCardPayment.class);
                break;
            case 2:
                ps = context.getBean(UpiPaymentMethod.class);
                break;
            case 3:
                ps = context.getBean(DebitCardPayment.class);
                break;
            default:
                System.out.println("Invalid choice");
                return;
        }

        et.setPs(ps);

        et.payElectricityBill(500);
        et.payRent(10000);
    }
}
