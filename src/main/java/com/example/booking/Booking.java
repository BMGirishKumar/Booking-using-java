package com.example.booking;

public class Booking{
    private int id;
    private String customer;
    private double amount;
    public int getId(){
        return id;
    }
    public void setId(){
        this.id=id;
    }
    public String getCustomer(){
        return customer;
    }
    public void setCustomer(){
        this.customer=customer;
    }
    public double getAmount(){
        return amount;
    }
    public void setAmount(){
        this.amount=amount;
    }
}