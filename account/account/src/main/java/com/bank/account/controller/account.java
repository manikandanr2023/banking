package com.bank.account.controller;

import com.bank.account.constants.AccountsConstant;
import com.bank.account.dto.CustomersDto;
import com.bank.account.dto.ResponseDto;
import com.bank.account.service.IAccountsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class account {

    @Autowired
    private IAccountsService iAccountsService;

   @PostMapping("/create")
    public ResponseEntity<ResponseDto> createAccount(@RequestBody CustomersDto customersDto){
       iAccountsService.createAccount(customersDto);
       return ResponseEntity.status(HttpStatus.CREATED).body(new ResponseDto(AccountsConstant.STATUS_201,AccountsConstant.MESSAGE_201));
   }
}
