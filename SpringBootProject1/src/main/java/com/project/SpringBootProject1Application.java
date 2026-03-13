package com.project;

import com.project.entity.Transaction;
import com.project.service.FinanceService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Map;

@SpringBootApplication
public class SpringBootProject1Application {

    public static void main(String[] args) {
        SpringApplication.run(SpringBootProject1Application.class, args);
    }
    @Bean
    CommandLineRunner run(FinanceService financeService) {

        return args -> {

            System.out.println("------ FINANCE REPORT ------");

            double income = financeService.totalIncome();
            double expense = financeService.totalExpense();
            double savings = financeService.calculateSavings();

            System.out.println("Total Income: " + income);
            System.out.println("Total Expense: " + expense);
            System.out.println("Savings: " + savings);

            System.out.println("\n------ ALL TRANSACTIONS ------");

            financeService.getAllTransactions().forEach(t ->
                    System.out.println(
                            t.getDescription() + " | " +
                                    t.getAmount() + " | " +
                                    t.getType()
                    )
            );

            System.out.println("\n------ HIGHEST EXPENSE ------");

            Transaction highest = financeService.highestExpense();

            if(highest != null){
                System.out.println(
                        highest.getDescription() +
                                " -> " + highest.getAmount()
                );
            }

            System.out.println("\n------ CATEGORY REPORT ------");

            Map<String, Double> report =
                    financeService.categoryExpenseReport();

            report.forEach((category, amount) ->
                    System.out.println(category + " -> " + amount)
            );

        };
    }
}
