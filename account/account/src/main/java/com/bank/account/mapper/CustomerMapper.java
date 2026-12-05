package com.bank.account.mapper;

import com.bank.account.dto.CustomersDto;
import com.bank.account.entity.Customer;

public class CustomerMapper {

public static CustomersDto mapToCustomerDto(Customer customer,CustomersDto customersDto){
    customersDto.setName(customer.getName());
    customersDto.setEmail(customer.getEmail());
    customersDto.setMobileNumber(customer.getMobileNumber());
    return customersDto;
}

public static Customer mapToCustomer(CustomersDto customersDto, Customer customer){
    customer.setName(customersDto.getName());
    customer.setEmail(customersDto.getEmail());
    customer.setMobileNumber(customersDto.getMobileNumber());
    return customer;
}
}
