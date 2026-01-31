package systemdesign;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
public class Expenseservice {
   private final List<Expense> expenses = new ArrayList<>();
   private final String FILE_NAME = "expenses.txt";

    public Expenseservice() {
        loadExpensesFromFile();
    }

    public void addExpense(String category, double amount, String date, String description) {
        expenses.add(new Expense(category, amount, date, description));
        saveExpensesToFile();
        System.out.println("Expense added successfully!");
    }
    public void viewAllExpenses(){
        if(expenses.isEmpty()){
            System.out.println("No expenses to show.");
            return;
        }
        System.out.println("\n--- All Expenses ---");
        for (Expense e : expenses) {
            System.out.println(e);
        }
    }
    public void deleteExpense(int id){
        Iterator<Expense> iterator = expenses.iterator();
        while(iterator.hasNext()){
            Expense e = iterator.next();
          if (e.getId() == id) {
          iterator.remove(); // ✅ Safe removal
          System.out.println("Expense with ID " + id + " deleted successfully.");
          return;}
        }
    }
    public void updateExpense(int id,Scanner t){
        for(Expense e:expenses){
            if(e.getId()==id){
                System.out.println("Enter choice to update:");
                System.out.println("1. Category");
                System.out.println("2. Amount");
                System.out.println("3. Date");
                System.out.println("4. Description");
               
                int choice = t.nextInt();
                switch(choice){
                    case 1 -> {
                        System.out.println("Enter new Category:");
                        String category = t.next();
                        e.setCategory(category);
                    }
                    case 2 -> {
                        System.out.println("Enter new Amount:");
                        double amount = t.nextDouble();
                        e.setAmount(amount);
                    }
                    case 3 -> {
                        System.out.println("Enter new Date (YYYY-MM-DD):");
                        String date = t.next();
                        e.setDate(date);
                    }
                    case 4 -> {
                        System.out.println("Enter new Description:");
                        t.nextLine(); // Consume newline
                        String description = t.nextLine();
                        e.setDescription(description);
                    }
                    default -> System.out.println("Invalid choice.");
                }
                System.out.println("Expense with ID " + id + " updated successfully.");
                return;
            }
        }
        System.out.println("Expense with ID " + id + " not found.");
    }
    public void filterExpensesByDate(String date){
        boolean found = false;
        for(Expense e:expenses){
             if (e.getDate().equalsIgnoreCase(date)) {
                System.out.println("Category: " + e.getCategory() + ", Amount: " + e.getAmount() + ", Date: " + e.getDate() + ", Description: " + e.getDescription());
                found = true;
            }
        }
        if(!found){
            System.out.println("No expenses found for the date: " + date);
        }
    }
     public void filterExpensesByCategory(String category){
        boolean found = false;
        for(Expense e:expenses){
           if (e.getCategory().equalsIgnoreCase(category)){
                System.out.println("Category: " + e.getCategory() + ", Amount: " + e.getAmount() + ", Date: " + e.getDate() + ", Description: " + e.getDescription());
                found = true;
            }
        }
        if(!found){
            System.out.println("No expenses found for the category: " + category);
        }
    }
    public void viewTotalExpenses(){
        double total = 0;
        for(Expense e:expenses){
            total += e.getAmount();
        }
        System.out.println("Total Expenses Amount: " + total);
    }
    public void saveExpensesToFile(){
        try(BufferedWriter bw=new BufferedWriter(new FileWriter(FILE_NAME))){
                bw.write("ID,Category,Amount,Date,Description");
                bw.newLine();
            for(Expense e:expenses){
                bw.write(e.toFileString());
                bw.newLine();
            }
        }
        catch(IOException e){
            System.out.println("Error saving expenses to file: " + e.getMessage());
        }
    }
    public final void loadExpensesFromFile(){
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try(BufferedReader br=new BufferedReader(new FileReader(FILE_NAME))){
            String Line;
            boolean skipHeader = true;
            // Skip header row
         
            while((Line=br.readLine())!=null){
               if (skipHeader) {
                skipHeader = false;
                continue;
            }
                String[] parts = Line.split(",");
                int id=Integer.parseInt(parts[0]);
                String category=parts[1];
                double amount=Double.parseDouble(parts[2]);
                String date=parts[3];
                String description=parts[4];
                expenses.add(new Expense(id,category,amount,date,description));

            }
        }
        catch(IOException e){
            System.out.println("Error loading expenses from file: " + e.getMessage());
        }
    }
    public void viewMonthlyTotal(String monthYear){
        double total = 0;
        boolean found = false;
        for(Expense e:expenses){
            if(e.getDate().startsWith(monthYear)){
                total += e.getAmount();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No expenses found for the month: " + monthYear);
            
        }
        else{
        System.out.println("Total Expenses for " + monthYear + ": " + total);
        }
    }
    public void viewHighestExpense(){
        if(expenses.isEmpty()){
            System.out.println("No expenses to analyze.");
            return;
        }
        Expense highest = expenses.get(0);
        for(Expense e:expenses){
            if(e.getAmount()>highest.getAmount()){
                highest = e;
            }
        }
        System.out.println("Highest Expense:");
        System.out.println(highest);
    }
    public void viewHighestSpendingCategory(){
        if(expenses.isEmpty()){
            System.out.println("No expenses to analyze.");
            return;
        }
        // Calculate total spending per category
         Map<String, Double> categoryTotal = new HashMap<>();

        for(Expense e:expenses){
            categoryTotal.put(
            e.getCategory(), 
            categoryTotal.getOrDefault(e.getCategory(), 0.0) + e.getAmount());
        }
        // Find the category with the highest total
        String highestCategory = null;
        double highestTotal = 0;
        for(String category: categoryTotal.keySet()){
            double total = categoryTotal.get(category);
            if(total > highestTotal){
                highestTotal = total;
                highestCategory = category;
            }
        }
        System.out.println("Highest Spending Category: " + highestCategory + " with total amount: " + highestTotal);
    }
    public void viewDailySummary(String date){
        double total = 0;
        boolean found = false;
        System.out.println("Expenses for " + date + ":");
        for(Expense e:expenses){
            if(e.getDate().equalsIgnoreCase(date)){
                System.out.println(e);
                total += e.getAmount();
                found = true;
            }
        }
        if(!found){
            System.out.println("No expenses found for the date: " + date);
        } else {
            System.out.println("Total Expenses for " + date + ": " + total);
        }
    }

}
