package org.example;

public class UpiPaymentMethod implements PaymentService{
    @Override
    public void pay(double amount)
    {
        System.out.println("Paid using upiPaymentMethod "+amount);
    }
}
