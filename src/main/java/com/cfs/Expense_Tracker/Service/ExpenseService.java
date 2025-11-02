package com.cfs.Expense_Tracker.Service;

import com.cfs.Expense_Tracker.Repository.ExpenseRepository;
import com.cfs.Expense_Tracker.entity.Expense;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {

    private final ExpenseRepository repo;

    public ExpenseService(ExpenseRepository repo) {
        this.repo = repo;
    }

    // 🟢 1️⃣ Get all expenses
    public List<Expense> getAllExpenses() {
        return repo.findAll();
    }

    // 🟢 2️⃣ Get a single expense by ID
    public Optional<Expense> getExpenseById(Long id) {
        return repo.findById(id);
    }

    // 🟢 3️⃣ Create a new expense
    public Expense createExpense(Expense expense) {
        return repo.save(expense);
    }

    // 🟢 4️⃣ Update an existing expense
    public Expense updateExpense(Long id, Expense updatedExpense) {
        return repo.findById(id).map(existing -> {
            existing.setTitle(updatedExpense.getTitle());
            existing.setCategory(updatedExpense.getCategory());
            existing.setAmount(updatedExpense.getAmount());
            existing.setDate(updatedExpense.getDate());
            return repo.save(existing);
        }).orElseGet(() -> {
            updatedExpense.setId(id);
            return repo.save(updatedExpense);
        });
    }

    // 🟢 5️⃣ Delete an expense
    public void deleteExpense(Long id) {
        repo.deleteById(id);
    }

    // 🟢 6️⃣ Get expenses between two dates
    public List<Expense> getByDateRange(LocalDate from, LocalDate to) {
        return repo.findAllByDateBetween(from, to);
    }

    // 🟢 7️⃣ Get expenses by category
    public List<Expense> getByCategory(String category) {
        return repo.findAllByCategory(category);
    }

    // 🟢 8️⃣ Calculate total expense for a given month
    public Double getTotalForMonth(int year, int month) {
        LocalDate from = LocalDate.of(year, month, 1);
        LocalDate to = from.withDayOfMonth(from.lengthOfMonth());
        return repo.findAllByDateBetween(from, to)
                .stream()
                .mapToDouble(e -> e.getAmount() == null ? 0.0 : e.getAmount())
                .sum();
    }
}
