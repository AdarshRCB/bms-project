package banking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import banking.entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByAccounts_Id(Long id);

}