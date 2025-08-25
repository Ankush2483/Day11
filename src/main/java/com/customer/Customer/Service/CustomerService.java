package com.customer.Customer.Service;

import com.customer.Customer.Entity.Customer;

public interface CustomerService {
    Customer getCustomer(Long id );

    String addCustomer (Customer customer);

    String updateCustomer(Customer customer);

}
