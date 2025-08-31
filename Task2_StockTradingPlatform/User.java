import java.util.Map;
import java.util.HashMap;
import java.text.DecimalFormat;

public class User {
    private String name;
    private double balance;
    private Map<String, Integer> portfolio;
    private static final DecimalFormat DF = new DecimalFormat("#.##");

    public User(String name, double balance) {
        this.name = name;
        this.balance = balance;
        this.portfolio = new HashMap<>();
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public void buyStock(Stock stock, int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity must be positive.");
            return;
        }
        double cost = stock.getPrice() * quantity;
        if (cost <= balance) {
            balance -= cost;
            portfolio.put(stock.getSymbol(), portfolio.getOrDefault(stock.getSymbol(), 0) + quantity);
            System.out.println("Bought " + quantity + " shares of " + stock.getSymbol());
        } else {
            System.out.println("Insufficient balance! Need " + DF.format(cost) + " but have " + DF.format(balance));
        }
    }

    public void sellStock(Stock stock, int quantity) {
        if (quantity <= 0) {
            System.out.println("Quantity must be positive.");
            return;
        }
        int owned = portfolio.getOrDefault(stock.getSymbol(), 0);
        if (owned >= quantity) {
            balance += stock.getPrice() * quantity;
            int remaining = owned - quantity;
            if (remaining == 0) portfolio.remove(stock.getSymbol()); else portfolio.put(stock.getSymbol(), remaining);
            System.out.println("Sold " + quantity + " shares of " + stock.getSymbol());
        } else {
            System.out.println("Not enough shares to sell! Owned: " + owned);
        }
    }

    public void viewPortfolio() {
        System.out.println("Portfolio for " + name + ":");
        if (portfolio.isEmpty()) {
            System.out.println("  (no holdings)"); 
        } else {
            for (Map.Entry<String, Integer> e : portfolio.entrySet()) {
                System.out.println("  " + e.getKey() + " : " + e.getValue());
            }
        }
        System.out.println("Cash balance: $" + DF.format(balance));
    }
}
