package banking.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import banking.entity.Account;
import banking.entity.Transaction;
import banking.repository.AccountRepository;
import banking.repository.TransactionRepository;

@Service
public class AccountService {

	private final AccountRepository accountRepository;
	private final TransactionRepository transactionRepository;

	public AccountService(AccountRepository accountRepository, TransactionRepository transactionRepository) {
		this.accountRepository = accountRepository;
		this.transactionRepository = transactionRepository;
	}

	public Account createAccount(Account account) {
		if (account.getBalance() == 0.0) { // default balance if not set
			account.setBalance(0.0);
		}
		return accountRepository.save(account);
	}

	public Account getAccount(Long accountId) {
		return accountRepository.findById(accountId)
				.orElseThrow(() -> new RuntimeException("Account not found with id " + accountId));
	}

	// Deposit
	@Transactional
	public void deposit(Long accountId, Double amount) {
		Account account = getAccount(accountId);
		account.setBalance(account.getBalance() + amount);
		accountRepository.save(account);

		Transaction tx = new Transaction();
		tx.setType("DEPOSIT");
		tx.setAmount(amount);
		tx.setAccounts(account);
		transactionRepository.save(tx);
	}

	// Withdraw
	@Transactional
	public void withdraw(Long accountId, Double amount) {
		Account account = getAccount(accountId);
		if (account.getBalance() < amount) {
			throw new RuntimeException("Insufficient balance!");
		}
		account.setBalance(account.getBalance() - amount);
		accountRepository.save(account);

		Transaction tx = new Transaction();
		tx.setType("WITHDRAW");
		tx.setAmount(amount);
		tx.setAccounts(account);
		transactionRepository.save(tx);
	}

	// Transfer
	@Transactional
	public void transfer(Long fromAccountId, Long toAccountId, Double amount) {
		withdraw(fromAccountId, amount); // deduct from sender
		deposit(toAccountId, amount); // add to receiver

	}

	// Get transaction history
	public List<Transaction> getTransactionsByAccountId(Long id) {
		Account account = accountRepository.findById(id).orElseThrow(() -> new RuntimeException("Account not found"));
		return account.getTransactiions();
	}
}
