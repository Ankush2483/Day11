package com.customer.Customer.Exception;

public class NoSuchCustomerAlreadyExistsException  extends RuntimeException{
    private String message;
    public NoSuchCustomerAlreadyExistsException(){}

    public NoSuchCustomerAlreadyExistsException(String msg){
        super(msg);
        this.message=msg;
    }
}
