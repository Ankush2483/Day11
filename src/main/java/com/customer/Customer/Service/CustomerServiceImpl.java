package com.customer.Customer.Service;

import com.customer.Customer.Entity.Customer;
import com.customer.Customer.Exception.*;
import com.customer.Customer.Repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public Customer getCustomer(Long id) {
        return customerRepository.findById(id).orElseThrow(
                () -> new NoSuchElementException("NO CUSTOMER PRESENT WITH ID = " + id));
    }

    public String addCustomer(Customer customer) {
        Optional<Customer> existingCustomer = customerRepository.findById(customer.getId());
        if (!existingCustomer.isPresent()) {
            customerRepository.save(customer);
            return "Customer added successfully";
        } else {
            throw new CustomerAlreadyExistsException("Customer already exists!!");
        }
    }

    public String updateCustomer(Customer customer) {
        Optional<Customer> existingCustomer = customerRepository.findById(customer.getId());
        if (!existingCustomer.isPresent()) {
            throw new NoSuchCustomerAlreadyExistsException("No Such Customer exists!!");
        } else {
            existingCustomer.get().setName(customer.getName());
            existingCustomer.get().setAddress(customer.getAddress());
            customerRepository.save(existingCustomer.get());
            return "Record updated Successfully";
        }
    }
//    @ExceptionHandler(value = NoSuchCustomerAlreadyExistsException.class)
//    @ResponseStatus(HttpStatus.NOT_FOUND)
//    public ErrorResponse
//    handleNoSuchCustomerAlreadyExistException(NoSuchCustomerAlreadyExistsException ex){
//        return new ErrorResponse(HttpStatus.NOT_FOUND.value(),ex.getMessage());
//    }
//    @ExceptionHandler(value = NoSuchElementException.class)
//    @ResponseStatus(HttpStatus.NOT_FOUND)
//    public ErrorResponse handleNoSuchElementException(NoSuchElementException ex) {
//        return new ErrorResponse(HttpStatus.NOT_FOUND.value(), ex.getMessage());
//    }
}
