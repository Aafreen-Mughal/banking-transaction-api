package com.example.demo.service;
import com.example.demo.dto.AccountRequest;
import com.example.demo.dto.AccountResponse;
import com.example.demo.entity.Account;
import com.example.demo.exception.AccountNotFoundException;
import com.example.demo.exception.InsufficientBalanceException;
import com.example.demo.repository.AccountRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService{

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    // CREATE
  public AccountResponse createAccount(AccountRequest request) {

    Account account = new Account();

    account.setAccountNumber(request.getAccountNumber());
    account.setCustomerName(request.getCustomerName());
    account.setBalance(request.getBalance());

    Account savedAccount = accountRepository.save(account);

    return new AccountResponse(
            savedAccount.getId(),
            savedAccount.getAccountNumber(),
            savedAccount.getCustomerName(),
            savedAccount.getBalance()
    );
}

    // READ ALL
 public List<AccountResponse> getAllAccounts() {

    List<Account> accounts = accountRepository.findAll();

    return accounts.stream()
            .map(account -> new AccountResponse(
                    account.getId(),
                    account.getAccountNumber(),
                    account.getCustomerName(),
                   // account.getBalance()
            ))
            .toList();
}

    // READ ONE
  public AccountResponse getAccountById(Long id) {

    Account account = accountRepository.findById(id)
            .orElseThrow(() ->
                    new RuntimeException("Account not found")
            );

    return new AccountResponse(
            account.getId(),
            account.getAccountNumber(),
            account.getCustomerName()
          //  account.getBalance()
    );
}
    // UPDATE
    public Account updateAccount(Long id, Account updatedAccount) {

        Account existingAccount = getAccountById(id);

        existingAccount.setAccountNumber(
                updatedAccount.getAccountNumber()
        );

        existingAccount.setCustomerName(
                updatedAccount.getCustomerName()
        );

        existingAccount.setBalance(
                updatedAccount.getBalance()
        );

        if (existingAccount.getBalance() < 0) {
            throw new IllegalArgumentException(
                    "Balance cannot be negative"
            );
        }

        return accountRepository.save(existingAccount);
    }

    // PATCH - update only supplied fields
    public Account updateBalance(Long id, double balance) {

        Account account = getAccountById(id);

        if (balance < 0) {
            throw new IllegalArgumentException(
                    "Balance cannot be negative"
            );
        }

        account.setBalance(balance);

        return accountRepository.save(account);
    }

    // DELETE
    public void deleteAccount(Long id) {

        Account account = getAccountById(id);

        accountRepository.delete(account);
    }

    // DEPOSIT
    public Account deposit(Long id, double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Deposit amount must be greater than zero"
            );
        }

        Account account = getAccountById(id);

        account.setBalance(
                account.getBalance() + amount
        );

        return accountRepository.save(account);
    }

    // WITHDRAW
    public Account withdraw(Long id, double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Withdrawal amount must be greater than zero"
            );
        }

        Account account = getAccountById(id);

        if (account.getBalance() < amount) {
            throw new InsufficientBalanceException(
                    "Insufficient balance"
            );
        }

        account.setBalance(
                account.getBalance() - amount
        );

        return accountRepository.save(account);
    }
}