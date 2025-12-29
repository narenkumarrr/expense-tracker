package com.xpens.xpens.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.xpens.xpens.model.Expense;
import com.xpens.xpens.service.ExpenseService;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    @GetMapping
    public List<Expense> getAllExpenses() {
        return service.getAllExpenses();
    }

    /**
     * GET /api/expenses/{id}
     *
     * Added so clients can retrieve a single Expense by id. Returns
     * 200 OK with the Expense when found, or 404 NOT FOUND when missing.
     * Note: GET requests should not include a request body.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Expense> getExpenseById(@PathVariable int id) {
        Expense e = service.getExpenseById(id);
        return (e != null) ? ResponseEntity.ok(e) : ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @PostMapping
    public String addExpense(@RequestBody Expense expense) {
        service.addExpense(expense);
        return "Expense added successfully";
    }

    @PutMapping("/{id}")
    public String updateExpense(@PathVariable int id,
            @RequestBody Expense expense) {
        boolean updated = service.updateExpenseById(id, expense);
        return updated ? "Expense updated successfully" : "Expense not found";
    }

    @DeleteMapping("/{id}")
    public String deleteExpense(@PathVariable int id) {
        boolean deleted = service.deleteExpenseById(id);
        return deleted ? "Expense deleted successfully" : "Expense not found";
    }
}
