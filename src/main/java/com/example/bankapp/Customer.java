package com.example.bankapp;

import jakarta.persistence.*;

@Entity
@Table(name="customers") // matches table
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private double balance;

    public Customer(String name, double balance){
        this.name=name;
        this.balance=balance;
    }

    public Customer() {
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id=id;
    }

    public String getName(){
        return  name;
    }

    public void setName(String name){
        this.name=name;
    }

    public double getBalance(){
        return balance;
    }

    public void setBalance(double balance){
        this.balance=balance;
    }

    @Override
    // Optional: to string method for debugging
    public String toString() {
        return "Customer {" +
                "id=" + id +
                ", name=" + name + '\'' +
        ", balance =" + balance +
    '}';
    }
}
