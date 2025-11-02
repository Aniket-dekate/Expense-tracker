package com.cfs.Expense_Tracker.Repository;

import com.cfs.Expense_Tracker.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    // 🟢 Custom query methods based on field names in Expense.java
    List<Expense> findAllByCategory(String category);

    List<Expense> findAllByDateBetween(LocalDate from, LocalDate to);
}
