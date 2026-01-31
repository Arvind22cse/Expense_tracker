package systemdesign;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner t = new Scanner(System.in);
        Expenseservice expenseService = new Expenseservice();
        while(true) {
        System.out.println("Expense Tracker Menu:");
        System.out.println("1.Add Expense");
        System.out.println("2.View all Expense");
        System.out.println("3.Delete Expense");
        System.out.println("4.Update Expense");
        System.out.println("5.Filter Expenses by Date");
        System.out.println("6.Filter Expenses by Category");
        System.err.println("7.View Total Expenses");
        System.out.println("8. View Analytics & Reports");
        System.err.println("9.Exit");

        
            System.out.println("Enter your choice:");
            int choice = t.nextInt();
            
        switch (choice) {
            case 1 -> {
                System.out.println("Enter the Category:");
                String category = t.next();
                System.out.println("Enter the Amount:");
                double amount = t.nextDouble();
                System.out.println("Enter the Date (YYYY-MM-DD):");
                String date = t.next();
                t.nextLine();
                System.out.println("Enter the Description:");
                String description = t.nextLine();
                System.out.println("desc"+description);
                // ExpenseService expense = new ExpenseService(category, amount, date, description);
                expenseService.addExpense(category, amount, date, description);

                }
            case 2 -> {
                System.out.println("All Expenses:");
                expenseService.viewAllExpenses();
                }
            case 3 -> {
                System.out.println("Enter the Expense ID to delete:");
                int id = t.nextInt();
                expenseService.deleteExpense(id);
                }
            case 4 -> {
                System.out.println("Enter the Expense ID to update:");
                int id = t.nextInt();
                expenseService.updateExpense(id,t);
                }
            case 5 -> {
                System.out.println("Enter the Date to filter by (YYYY-MM-DD):");
                String date = t.next();
                expenseService.filterExpensesByDate(date);
                }
            case 6 -> {
                System.out.println("Enter the Category to filter by:");
                String category = t.next();
                expenseService.filterExpensesByCategory(category);
                }
            case 7 -> {
                System.out.println("Total Expenses:");
                expenseService.viewTotalExpenses();
                }
            case 8 -> {
                System.out.println("Analytics menu:");
                System.out.println("1. Monthly Total");
                System.out.println("2.Highest Expense");
                System.out.println("3.Highest Spending Category");
                System.out.println("4.Daily Summary");

                 System.out.print("Choose option: ");
                 int opt = t.nextInt();   // reads 8

                 switch (opt) {
                     case 1 -> 
                     {
                        System.out.println("Enter year and month (YYYY-MM):");
                        String monthYear = t.next();
                        expenseService.viewMonthlyTotal(monthYear);

                        }
                     case 2 -> expenseService.viewHighestExpense();
                     case 3 -> expenseService.viewHighestSpendingCategory();
                     case 4 ->{ 
                        System.out.println("Enter date (YYYY-MM-DD):");
                        String date = t.next();
                        expenseService.viewDailySummary(date);
                     }
                     default -> System.out.println("Invalid option!");
                 }

                
            }
           case 9-> {
                    System.out.println("Exiting... Goodbye!");
                    return;
           }

            default ->System.out.println("Invalid option!");

           
        }
           
                   

        }
    }
}
