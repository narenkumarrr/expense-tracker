package com.xpens.xpens.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.xpens.xpens.model.Expense;

@Service
public class ExpenseService {

    private List<Expense> expenses = new ArrayList<>();
    private int currentId = 1;

    public void addExpense(Expense expense) {
        expense.id = currentId++;
        expenses.add(expense);
    }

    public List<Expense> getAllExpenses() {
        return expenses;
    }

    /**
     * Return the expense matching the given id, or null if not found.
     *
     * Change: added to support GET /api/expenses/{id} in the controller.
     */
    public Expense getExpenseById(int id) {
        for (Expense e : expenses) {
            if (e.id == id)
                return e;
        }
        return null;
    }

    public double getTotalExpense() {
        double total = 0;
        for (Expense e : expenses) {
            total += e.amount;
        }
        return total;
    }

    public boolean deleteExpenseById(int id) {
        for (int i = 0; i < expenses.size(); i++) { // only index based loop for deleting
            if (expenses.get(i).id == id) {
                expenses.remove(i);
                return true;
            }
        }
        return false;
    }

    public boolean updateExpenseById(int id, Expense newExpense) {
        for (Expense e : expenses) {
            if (e.id == id) {
                e.title = newExpense.title;
                e.amount = newExpense.amount;
                e.category = newExpense.category;
                return true;
            }
        }
        return false;
    }
}