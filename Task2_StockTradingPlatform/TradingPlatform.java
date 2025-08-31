import java.util.*;

public class TradingPlatform {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Map<String, Stock> stocks = new HashMap<>();
            stocks.put("AAPL", new Stock("AAPL", 150.0));
            stocks.put("GOOG", new Stock("GOOG", 2800.0));
            User user = new User("Alice", 10000.0);

            while (true) {
                System.out.println("\n===== Stock Trading Platform =====");
                System.out.println("1. View Stocks");
                System.out.println("2. Buy Stock");
                System.out.println("3. Sell Stock");
                System.out.println("4. View Portfolio");
                System.out.println("5. Exit");
                System.out.print("Choose: ");
                String choice = sc.nextLine().trim();

                switch (choice) {
                    case "1" -> {
                        for (Stock s : stocks.values()) {
                            System.out.println(s.getSymbol() + ": $" + s.getPrice());
                        }
                    }
                    case "2" -> {
                        System.out.print("Enter stock symbol: ");
                        String symBuy = sc.nextLine().trim().toUpperCase();
                        Stock stock = stocks.get(symBuy);
                        if (stock == null) {
                            System.out.println("Invalid symbol.");
                            break;
                        }
                        int qty = readPositiveInt(sc, "Enter quantity to buy: ");
                        user.buyStock(stock, qty);
                    }
                    case "3" -> {
                        System.out.print("Enter stock symbol: ");
                        String symSell = sc.nextLine().trim().toUpperCase();
                        Stock stockSell = stocks.get(symSell);
                        if (stockSell == null) {
                            System.out.println("Invalid symbol.");
                            break;
                        }
                        int qSell = readPositiveInt(sc, "Enter quantity to sell: ");
                        user.sellStock(stockSell, qSell);
                    }
                    case "4" -> user.viewPortfolio();
                    case "5" -> {
                        System.out.println("Goodbye!"); 
                        return;
                    }
                    default -> System.out.println("Invalid choice!");
                }
            }
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static int readPositiveInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                int v = Integer.parseInt(line);
                if (v > 0) return v;
                System.out.println("Enter a positive integer.");
            } catch (NumberFormatException ex) {
                System.out.println("Invalid number, try again.");
            }
        }
    }
}
