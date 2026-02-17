package org.example;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Configuration
public class MySpringConfiguration {
    @Bean
    public CreditCardPayment creditCardPayment() {
        return new CreditCardPayment();
    }
    @Bean
    public UpiPaymentMethod upiPaymentMethod() {
        return new UpiPaymentMethod();
    }// Default bean (can be changed later)
    @Bean
    public DebitCardPayment DebitCardPayment() {
        return new DebitCardPayment();
    }
    @Bean
    public ExpenseTracker expenseTracker() {
        return new ExpenseTracker(creditCardPayment());
    }
}
