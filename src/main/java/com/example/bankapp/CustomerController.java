package com.example.bankapp;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService service;
    public CustomerController(CustomerService service){
        this.service = service;
    }

    @PostMapping
    public Customer createCustomer(@RequestBody Customer customer) {
        return service.createCustomer(customer.getName(), customer.getBalance());
    }

    // view all accounts
    @GetMapping
    public List<Customer> getAllCustomers() {
        return service.getAllCustomers();
    }

    // Deposit money
    @PutMapping("/deposit/{id}")
    public Customer deposit(@PathVariable Integer id, @RequestParam double amount) {
        return service.deposit(id, amount);
    }

    // withdraw money

    @PutMapping("/withdraw/{id}")
    public Customer withdraw(@PathVariable Integer id, @RequestParam double amount) {
        return service.withdraw(id, amount);
    }

    // delete account

    @DeleteMapping("/withdraw/{id}")
    public void deleteCustomer(@PathVariable Integer id) {
        service.deleteCustomer(id);
    }
}