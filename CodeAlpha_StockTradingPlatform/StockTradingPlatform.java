import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Stock {
    String symbol;
    double price;

    Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }
}

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stock[] market = {
                new Stock("TCS", 3500),
                new Stock("INFY", 1500),
                new Stock("RELIANCE", 2800)
        };

        Map<String, Integer> portfolio = new HashMap<>();

        double balance = 10000;

        while (true) {

            System.out.println("\n===== Stock Trading Platform =====");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Stocks");
                    for (Stock s : market) {
                        System.out.println(s.symbol + " - ₹" + s.price);
                    }
                    break;

                case 2:
                    System.out.print("Enter Stock Symbol: ");
                    String buySymbol = sc.next().toUpperCase();

                    System.out.print("Enter Quantity: ");
                    int buyQty = sc.nextInt();

                    for (Stock s : market) {
                        if (s.symbol.equals(buySymbol)) {

                            double cost = s.price * buyQty;

                            if (cost <= balance) {
                                balance -= cost;

                                portfolio.put(
                                        buySymbol,
                                        portfolio.getOrDefault(buySymbol, 0) + buyQty
                                );

                                System.out.println("Stock Purchased Successfully");
                            } else {
                                System.out.println("Insufficient Balance");
                            }
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Stock Symbol: ");
                    String sellSymbol = sc.next().toUpperCase();

                    System.out.print("Enter Quantity: ");
                    int sellQty = sc.nextInt();

                    if (portfolio.containsKey(sellSymbol)
                            && portfolio.get(sellSymbol) >= sellQty) {

                        for (Stock s : market) {

                            if (s.symbol.equals(sellSymbol)) {

                                balance += s.price * sellQty;

                                portfolio.put(
                                        sellSymbol,
                                        portfolio.get(sellSymbol) - sellQty
                                );

                                System.out.println("Stock Sold Successfully");
                            }
                        }
                    } else {
                        System.out.println("Not Enough Shares");
                    }

                    break;

                case 4:
                    System.out.println("\nPortfolio");
                    System.out.println("Balance : ₹" + balance);

                    for (String stock : portfolio.keySet()) {
                        System.out.println(stock + " : " + portfolio.get(stock));
                    }
                    break;

                case 5:
                    System.out.println("Thank You");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}