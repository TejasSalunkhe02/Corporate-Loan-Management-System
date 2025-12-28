package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Customer;
import com.examly.springapp.repository.CustomerRepo;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerRepo customerRepo;

    // 1. ADD CUSTOMER
    @PostMapping
    public ResponseEntity<Customer> addCustomer(@RequestBody(required = false) Customer customer) {
        if (customer == null) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        Customer savedCustomer = customerRepo.save(customer);
        return new ResponseEntity<>(savedCustomer, HttpStatus.CREATED);
    }

    // 2. GET ALL CUSTOMERS
    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return new ResponseEntity<>(customerRepo.findAll(), HttpStatus.OK);
    }

    // 3. GET BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        Optional<Customer> customer = customerRepo.findById(id);
        if (customer.isPresent()) {
            return new ResponseEntity<>(customer.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    // 4. UPDATE CUSTOMER
    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Long id, @RequestBody Customer customer) {
        if (!customerRepo.existsById(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        customer.setCustomerId(id);
        Customer updated = customerRepo.save(customer);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    // 5. GET BY EMAIL
    @GetMapping("/email/{email}")
    public ResponseEntity<String> getCustomerByEmail(@PathVariable String email) {
        Optional<Customer> customer = customerRepo.findByEmail(email);
        if (customer.isPresent()) {
            return new ResponseEntity<>(customer.get().getCustomerName(), HttpStatus.OK);
        }
        return new ResponseEntity<>("Customer not found with email: " + email, HttpStatus.NOT_FOUND);
    }

   
    // 6. GET BY CREDIT SCORE
    @GetMapping("/creditScore/{score}")
    public ResponseEntity<Object> getCustomersByCreditScore(@PathVariable Double score) {
        List<Customer> customers = customerRepo.findByCreditScoreGreaterThanEqual(score);
        if (customers.isEmpty()) {
            return new ResponseEntity<>("No customers found with credit score >= " + score, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(customers, HttpStatus.OK);
    }

    // 7. PAGINATION
    @GetMapping("/page/{page}/{size}")
    public Page<Customer> getCustomersWithPagination(@PathVariable int page, @PathVariable int size) {
        return customerRepo.findAll(PageRequest.of(page, size));
    }

    // 8. DELETE CUSTOMER (Target of your Test 24)
    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteCustomer(@PathVariable Long id) {
        if (customerRepo.existsById(id)) {
            customerRepo.deleteById(id);
            return new ResponseEntity<>(true, HttpStatus.OK);
        }
        return new ResponseEntity<>(false, HttpStatus.NOT_FOUND);
    }
}