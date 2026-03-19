package com.example.bankapp;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository){
        this.repository = repository;
    }

    public Customer createCustomer(String name, double balance){
        Customer customer = new Customer(name, balance);
        return repository.save(customer);
    }

    public List<Customer> getAllCustomers(){
        return repository.findAll();
    }

    public Customer deposit(Integer id, double amount){
        Customer customer = repository.findById(id).orElse(null);
        if(customer != null && amount >0){
            customer.setBalance(customer.getBalance() + amount);

            return repository.save(customer);
        }

        return null;
    }

    public Customer withdraw(Integer id, double amount){
        Customer customer = repository.findById(id).orElse(null);
        if (customer != null && amount > 0 && customer.getBalance() >= amount) {
            customer.setBalance(customer.getBalance()- amount);
            return repository.save(customer);
        }
        return  null;

    }

    public void deleteCustomer(Integer id){
        repository.deleteById(id);
    }
}
