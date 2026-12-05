package com.bank.account.service;

import com.bank.account.dto.CustomersDto;

public interface IAccountsService {

    void createAccount(CustomersDto customersDto);


    CustomersDto fetchAccount(String mobileNumber);


    boolean updateAccount(CustomersDto customersDto);

    boolean deleteAccount(CustomersDto customersDto);
}

