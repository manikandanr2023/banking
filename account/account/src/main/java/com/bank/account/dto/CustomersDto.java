package com.bank.account.dto;

import lombok.Data;

@Data
public class CustomersDto {

    private String name;

    private String email;

    private  String mobileNumber;

    private AccountsDto accountsDto;
}
