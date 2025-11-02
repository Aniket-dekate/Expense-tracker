package com.cfs.Expense_Tracker.controller;

import com.cfs.Expense_Tracker.entity.Expense;
import com.cfs.Expense_Tracker.Service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    private final ExpenseService service;

    @Autowired
    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    // 🟢 1. Get all expenses
    @GetMapping
    public List<Expense> getAllExpenses() {
        return service.getAllExpenses();
    }

    // 🟢 2. Get a single expense by ID
    @GetMapping("/{id}")
    public Optional<Expense> getExpenseById(@PathVariable Long id) {
        return service.getExpenseById(id);
    }

    // 🟢 3. Create a new expense
    @PostMapping
    public Expense createExpense(@RequestBody Expense expense) {
        return service.createExpense(expense);
    }

    // 🟢 4. Update an expense
    @PutMapping("/{id}")
    public Expense updateExpense(@PathVariable Long id, @RequestBody Expense expense) {
        return service.updateExpense(id, expense);
    }

    // 🟢 5. Delete an expense
    @DeleteMapping("/{id}")
    public void deleteExpense(@PathVariable Long id) {
        service.deleteExpense(id);
    }

    // 🟢 6. Filter expenses by date range (e.g. /api/expenses/date?from=2025-01-01&to=2025-01-31)
    @GetMapping("/date")
    public List<Expense> getByDateRange(@RequestParam LocalDate from, @RequestParam LocalDate to) {
        return service.getByDateRange(from, to);
    }

    // 🟢 7. Filter expenses by category
    @GetMapping("/category/{category}")
    public List<Expense> getByCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }

    // 🟢 8. Get total expense for a month
    @GetMapping("/total")
    public Double getTotalForMonth(@RequestParam int year, @RequestParam int month) {
        return service.getTotalForMonth(year, month);
    }
}
