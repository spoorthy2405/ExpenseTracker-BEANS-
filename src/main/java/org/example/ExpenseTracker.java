package org.example;

public class ExpenseTracker {
    private PaymentService ps;

    public ExpenseTracker() {
    }
    public ExpenseTracker(PaymentService ps) {
        this.ps = ps;
    }

    public PaymentService getPs() {
        return ps;
    }

    public void setPs(PaymentService ps) {
        this.ps = ps;
    }
    public void payElectricityBill(double amount){
        ps.pay(amount);
    }
    public void payRent(double amount){
        ps.pay(amount);
    }


}
