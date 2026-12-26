package com.workintech.s18d4.controller;

import com.workintech.s18d4.dto.AccountResponse;
import com.workintech.s18d4.entity.Account;
import com.workintech.s18d4.entity.Customer;
import com.workintech.s18d4.service.AccountService;
import com.workintech.s18d4.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/account")
public class AccountController {

    private final AccountService accountService;
    private final CustomerService customerService;

    public AccountController(
            AccountService accountService,
            CustomerService customerService) {
        this.accountService = accountService;
        this.customerService = customerService;
    }

    @GetMapping
    public List<AccountResponse> findAll() {
        return accountService.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public AccountResponse find(@PathVariable Long id) {
        return convertToResponse(accountService.find(id));
    }

    @PostMapping("/{customerId}")
    public AccountResponse save(
            @PathVariable Long customerId,
            @RequestBody Account account) {

        Customer customer = customerService.find(customerId);

        account.setCustomer(customer);

        if (customer != null) {
            if (customer.getAccounts() == null) {
                customer.setAccounts(new java.util.ArrayList<>());
            }

            if (!customer.getAccounts().contains(account)) {
                customer.getAccounts().add(account);
            }
        }

        return convertToResponse(accountService.save(account));
    }

    @PutMapping("/{customerId}")
    public AccountResponse update(
            @PathVariable Long customerId,
            @RequestBody Account account) {

        Customer customer = customerService.find(customerId);

        Account existingAccount = accountService.find(account.getId());

        if (existingAccount == null) {
            return null;
        }

        existingAccount.setAccountName(account.getAccountName());
        existingAccount.setMoneyAmount(account.getMoneyAmount());
        existingAccount.setCustomer(customer);

        return convertToResponse(accountService.save(existingAccount));
    }

    @DeleteMapping("/{id}")
    public AccountResponse delete(@PathVariable Long id) {

        Account account = accountService.find(id);

        Account deletedAccount = accountService.delete(id);

        return convertToResponse(
                deletedAccount != null ? deletedAccount : account
        );
    }

    private AccountResponse convertToResponse(Account account) {
        if (account == null) {
            return null;
        }

        return new AccountResponse(
                account.getId(),
                account.getAccountName(),
                account.getMoneyAmount()
        );
    }
}