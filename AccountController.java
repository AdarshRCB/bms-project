package banking.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import banking.entity.Account;
import banking.entity.Transaction;
import banking.service.AccountService;

@RestController
@RequestMapping("/accounts")
public class AccountController {
	
	 private final AccountService accountService;

	    public AccountController(AccountService accountService) {
	        this.accountService = accountService;
	    }

	    // Create new account
	    @PostMapping
	    public Account createAccount(@RequestBody Account account) {
	        return accountService.createAccount(account);
	    }

	    // Get account by ID
	    @GetMapping("/{id}")
	    public Account getAccount(@PathVariable Long id) {
	        return accountService.getAccount(id);
	    }

	    // Deposit
	    @PostMapping("/{id}/deposit")
	    public String deposit(@PathVariable Long id, @RequestParam Double amount) {
	        accountService.deposit(id, amount);
	        return "Deposited " + amount + " to account " + id;
	    }

	    // Withdraw
	    @PostMapping("/{id}/withdraw")
	    public String withdraw(@PathVariable Long id, @RequestParam Double amount) {
	        accountService.withdraw(id, amount);
	        return "Withdrew " + amount + " from account " + id;
	    }

	    // Transfer
	    @PostMapping("/transfer")
	    public String transfer(@RequestParam Long fromId,
	                           @RequestParam Long toId,
	                           @RequestParam Double amount) {
	        accountService.transfer(fromId, toId, amount);
	        return "Transferred " + amount + " from account " + fromId + " to account " + toId;
	    }

	    // Transaction history
	    @GetMapping("/{id}/transactions")
	    public List<Transaction> getTransactions(@PathVariable Long id) {
	        return accountService.getTransactionsByAccountId(id);
	    }

}
