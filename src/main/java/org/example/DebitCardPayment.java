package org.example;

public class DebitCardPayment implements PaymentService{
    @Override
    public void pay(double amount){

        System.out.println("paid using Debtcard method :"+amount);
    }
}
