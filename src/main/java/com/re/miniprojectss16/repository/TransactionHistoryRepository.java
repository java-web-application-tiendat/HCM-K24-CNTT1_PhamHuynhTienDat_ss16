package com.re.miniprojectss16.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.math.BigDecimal;
import java.util.List;

import com.re.miniprojectss16.entity.TransactionHistory;

public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory, Long> {
    
    Page<TransactionHistory> findAllByWalletId(Long walletId, Pageable pageable);

    @Query("SELECT t FROM TransactionHistory t WHERE t.amount > :amount")
    List<TransactionHistory> findTransactionsGreaterThanAmount(BigDecimal amount);
}
