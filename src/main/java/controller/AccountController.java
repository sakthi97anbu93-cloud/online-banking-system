package com.example.online_banking_system.controller;

import com.example.online_banking_system.entity.Account;
import com.example.online_banking_system.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.online_banking_system.entity.Transaction;
import com.example.online_banking_system.dto.TransferRequest;

import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService service;

    @PostMapping
    public Account createAccount(@RequestBody Account account) {
        return service.createAccount(account);
    }

    @GetMapping
    public List<Account> getAllAccounts() {
        return service.getAllAccounts();
    }

    @GetMapping("/{id}")
    public Account getAccount(@PathVariable int id) {
        return service.getAccountById(id);
    }
    @PatchMapping("/{id}/deposit/{amount}")
    public Account deposit(@PathVariable int id,
                           @PathVariable double amount) {

        return service.deposit(id, amount);
    }@PatchMapping("/{id}/withdraw/{amount}")
    public String withdraw(@PathVariable int id,
                           @PathVariable double amount) {

        return service.withdraw(id, amount);
    }
    @DeleteMapping("/{id}")
    public String deleteAccount(@PathVariable int id) {

        return service.deleteAccount(id);
    }
    @GetMapping("/{id}/transactions")
    public List<Transaction> getTransactions(@PathVariable int id) {

        return service.getTransactionsByAccountId(id);
    }
    @PostMapping("/transfer")
    public String transferMoney(
            @RequestBody TransferRequest request) {

        return service.transferMoney(
                request.getFromAccountId(),
                request.getToAccountId(),
                request.getAmount()
        );
    }
}