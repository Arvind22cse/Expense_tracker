package systemdesign;

public class Expense {
    private String category;
    private double amount;
    private String date;
    private String description;
    private static int counter = 1;
     private final int id;
    public Expense(String category, double amount, String date, String description) {
        this.id = counter++;
        this.category = category;
        this.amount = amount;
        this.date = date;
        this.description = description;
    }
    public Expense(int id, String category, double amount, String date, String description) {
        this.id = id;
        this.category = category;
        this.amount = amount;
        this.date = date;
        this.description = description;
        if(id>=counter){
            counter=id+1;
        }
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }
    public int getId() {
        return id;
    }
    public void setCategory(String category) {
        this.category = category;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }
    public void setDate(String date) {
        this.date = date;
    }
    public void setDescription(String description) {
        this.description = description;
    }
     @Override
    public String toString() {
        return "ID: " + id +
               " | Category: " + category +
               " | Amount: ₹" + amount +
               " | Date: " + date +
               " | Description: " + description;
    }
    public String toFileString() {
    return id + "," + category + "," + amount + "," + date + "," + description;
}

}