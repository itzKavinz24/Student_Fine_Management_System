package sms;

import java.time.LocalDate;

public class payment {

    private int id;
    private double amount;
    private String email;
    private LocalDate date;
    public payment(String email, int id, double amount, LocalDate date) {
        this.email = email;
        this.id = id;
        this.amount = amount;
        this.date = date;
    }
    public int getId() {
        return id;
    }
    public void setAmount(double amount) {
    	this.amount=amount;
    }

    public double getAmount() {
        return amount;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getDate() {
        return date;
    }
    @Override
    public String toString() {
        return "Payment ID: " + id +", Email: " + email +", Amount: " + amount +", Date: " + date;
    }
}