package com.project.service;

import org.springframework.stereotype.Service;
import com.project.repo.TransactionRepository;
import com.project.entity.Transaction;
import com.project.entity.TransactionType;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class FinanceService {

    private final TransactionRepository transactionRepository;

    public FinanceService(TransactionRepository transactionRepository){
        this.transactionRepository = transactionRepository;
    }

    // Total Income
    public double totalIncome(){
        List<Transaction> list =
                transactionRepository.findByType(TransactionType.INCOME);

        return list.stream()
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    // Total Expense
    public double totalExpense(){
        List<Transaction> list =
                transactionRepository.findByType(TransactionType.EXPENSE);

        return list.stream()
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    // Savings = Income - Expense
    public double calculateSavings(){
        return totalIncome() - totalExpense();
    }

    // Get all transactions
    public List<Transaction> getAllTransactions(){
        return transactionRepository.findAll();
    }

    // Get only income transactions
    public List<Transaction> getIncomeTransactions(){
        return transactionRepository.findByType(TransactionType.INCOME);
    }

    // Get only expense transactions
    public List<Transaction> getExpenseTransactions(){
        return transactionRepository.findByType(TransactionType.EXPENSE);
    }

    // Find highest expense transaction
    public Transaction highestExpense(){

        return transactionRepository.findByType(TransactionType.EXPENSE)
                .stream()
                .max((t1,t2) -> Double.compare(t1.getAmount(), t2.getAmount()))
                .orElse(null);
    }

    // Category wise spending report
    public Map<String, Double> categoryExpenseReport(){

        return transactionRepository.findByType(TransactionType.EXPENSE)
                .stream()
                .collect(Collectors.groupingBy(
                        t -> t.getCategory().getName(),
                        Collectors.summingDouble(Transaction::getAmount)
                ));
    }

}