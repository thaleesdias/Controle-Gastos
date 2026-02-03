package com.thales.controlegastos.controller;

import com.thales.controlegastos.model.Expense;
import com.thales.controlegastos.repository.ExpenseRepository;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseRepository repository;

    public ExpenseController(ExpenseRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Expense create(@RequestBody Expense expense) {
        return repository.save(expense);
    }


    @GetMapping
    public List<Expense> list() {
        return repository.findAll();
    }

    @GetMapping("/month")
    public List<Expense> listByMonth(@RequestParam int year, @RequestParam int month) {
        YearMonth ym = YearMonth.of(year, month);
        LocalDate start = ym.atDay(1);
        LocalDate end = ym.atEndOfMonth();

        return repository.findByDateBetween(start, end);
    }

    @GetMapping("/summary")
    public Map<String, Object> summary(@RequestParam int year, @RequestParam int month) {
        List<Expense> expenses = listByMonth(year, month);

        BigDecimal total = expenses.stream().map(Expense::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, BigDecimal> byCategory = expenses.stream().collect(Collectors.groupingBy(Expense::getCategory, Collectors.reducing(BigDecimal.ZERO, Expense::getAmount, BigDecimal::add)));

        Map<String, Object> result = new HashMap<>();
        result.put("total", total);
        result.put("byCategory", byCategory);
        result.put("count", expenses.size());

        return result;
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
