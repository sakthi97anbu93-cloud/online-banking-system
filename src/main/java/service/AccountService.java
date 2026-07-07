package com.example.online_banking_system.service;

import com.example.online_banking_system.entity.Account;
import com.example.online_banking_system.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.online_banking_system.entity.Transaction;
import com.example.online_banking_system.repository.TransactionRepository;

import java.time.LocalDateTime;

import java.util.List;

@Service
public class AccountService {

    @Autowired
    private AccountRepository repository;

    public Account createAccount(Account account) {
        return repository.save(account);
    }

    @Autowired
    private TransactionRepository transactionRepository;

    public List<Account> getAllAccounts() {
        return repository.findAll();
    }

    public Account getAccountById(int id) {
        return repository.findById(id).orElse(null);
    }

    public Account deposit(int id, double amount) {

        Account account = repository.findById(id).orElse(null);

        if (account != null) {

            account.setBalance(account.getBalance() + amount);

            Account updatedAccount = repository.save(account);

            Transaction transaction = new Transaction();

            transaction.setAccountId(id);
            transaction.setTransactionType("DEPOSIT");
            transaction.setAmount(amount);
            transaction.setTransactionTime(LocalDateTime.now());

            transactionRepository.save(transaction);

            return updatedAccount;
        }

        return null;
    }

    public String withdraw(int id, double amount) {

        Account account = repository.findById(id).orElse(null);

        if (account == null) {
            return "Account Not Found";
        }

        if (account.getBalance() < amount) {
            return "Insufficient Balance";
        }

        account.setBalance(account.getBalance() - amount);

        repository.save(account);

        Transaction transaction = new Transaction();

        transaction.setAccountId(id);
        transaction.setTransactionType("WITHDRAW");
        transaction.setAmount(amount);
        transaction.setTransactionTime(LocalDateTime.now());

        transactionRepository.save(transaction);

        return "Withdrawal Successful";
    }

    public String deleteAccount(int id) {

        repository.deleteById(id);

        return "Account Deleted Successfully";
    }

    public List<Transaction> getTransactionsByAccountId(int accountId) {

        return transactionRepository.findByAccountId(accountId);
    }

    public String transferMoney(int fromId,
                                int toId,
                                double amount) {

        Account sender =
                repository.findById(fromId).orElse(null);

        Account receiver =
                repository.findById(toId).orElse(null);

        if (sender == null || receiver == null) {
            return "Account Not Found";
        }

        if (sender.getBalance() < amount) {
            return "Insufficient Balance";
        }

        sender.setBalance(sender.getBalance() - amount);

        receiver.setBalance(receiver.getBalance() + amount);

        repository.save(sender);
        repository.save(receiver);

        Transaction senderTransaction = new Transaction();

        senderTransaction.setAccountId(fromId);
        senderTransaction.setTransactionType("TRANSFER_OUT");
        senderTransaction.setAmount(amount);
        senderTransaction.setTransactionTime(LocalDateTime.now());

        transactionRepository.save(senderTransaction);


        Transaction receiverTransaction = new Transaction();

        receiverTransaction.setAccountId(toId);
        receiverTransaction.setTransactionType("TRANSFER_IN");
        receiverTransaction.setAmount(amount);
        receiverTransaction.setTransactionTime(LocalDateTime.now());

        transactionRepository.save(receiverTransaction);
        return "Transfer Successful";
    }
}


