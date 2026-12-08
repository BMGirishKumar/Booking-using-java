package com.example.booking;

public class Booking{
    private int id=1;
    private String customer;
    private double amount;
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id=id;
    }
    public String getCustomer(){
        return customer;
    }
    public void setCustomer(String customer){
        this.customer=customer;
    }
    public double getAmount(){
        return amount;
    }
    public void setAmount(double amount){
        this.amount=amount;
    }
}