package com.example.demo.controller;
import com.example.demo.dto.AccountRequest;
import com.example.demo.dto.AccountResponse;
import com.example.demo.entity.Account;
import com.example.demo.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // CREATE
   @PostMapping
public ResponseEntity<AccountResponse> createAccount(
      @Valid  @RequestBody AccountRequest request) {

    AccountResponse createdAccount =
            accountService.createAccount(request);

    return new ResponseEntity<>(
            createdAccount,
            HttpStatus.CREATED
    );
}
}
    // READ ALL
    @GetMapping
    public ResponseEntity<List<AccountResponse>> getAllAccounts() {

        return ResponseEntity.ok(
                accountService.getAllAccounts()
        );
    }

    // READ ONE
@GetMapping("/{id}")
public ResponseEntity<AccountResponse> getAccountById(
        @PathVariable Long id) {

    return ResponseEntity.ok(
            accountService.getAccountById(id)
    );
}

    // FULL UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Account> updateAccount(
            @PathVariable Long id,
            @RequestBody Account account) {

        return ResponseEntity.ok(
                accountService.updateAccount(id, account)
        );
    }

    // PARTIAL UPDATE
    @PatchMapping("/{id}/balance")
    public ResponseEntity<Account> updateBalance(
            @PathVariable Long id,
            @RequestParam double balance) {

        return ResponseEntity.ok(
                accountService.updateBalance(id, balance)
        );
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccount(
            @PathVariable Long id) {

        accountService.deleteAccount(id);

        return ResponseEntity.noContent().build();
    }

    // DEPOSIT
    @PostMapping("/{id}/deposit")
    public ResponseEntity<Account> deposit(
            @PathVariable Long id,
            @RequestParam double amount) {

        return ResponseEntity.ok(
                accountService.deposit(id, amount)
        );
    }

    // WITHDRAW
    @PostMapping("/{id}/withdraw")
    public ResponseEntity<Account> withdraw(
            @PathVariable Long id,
            @RequestParam double amount) {

        return ResponseEntity.ok(
                accountService.withdraw(id, amount)
        );
    }
}