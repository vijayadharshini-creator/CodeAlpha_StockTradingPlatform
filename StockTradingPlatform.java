
import java.util.ArrayList;
import java.util.Scanner;

public class StockTradingPlatform {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stock[] stocks = {
            new Stock("TCS", 3500, 100),
            new Stock("INFOSYS", 1500, 100),
            new Stock("RELIANCE", 2800, 100),
            new Stock("WIPRO", 500, 100)
        };

        User user = new User("Vijay", 100000);

        int[] holdings = new int[stocks.length];

        ArrayList<Transaction> history = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stocks");
            System.out.println("3. Sell Stocks");
            System.out.println("4. View Portfolio");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\n--- MARKET DATA ---");

                    for (int i = 0; i < stocks.length; i++) {
                        stocks[i].displayStock();
                        System.out.println("----------------");
                    }
                    break;

                case 2:
                    System.out.println("\n--- BUY STOCKS ---");

                    for (int i = 0; i < stocks.length; i++) {
                        System.out.println(i + 1 + ". " +
                            stocks[i].stockName + " - Rs." +
                            stocks[i].price);
                    }

                    System.out.print("Select stock: ");
                    int buyChoice = sc.nextInt();

                    if (buyChoice < 1 || buyChoice > stocks.length) {
                        System.out.println("Invalid stock choice!");
                        break;
                    }

                    int buyIndex = buyChoice - 1;

                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();

                    if (buyQty <= 0) {
                        System.out.println("Invalid quantity!");
                    } else if (buyQty > stocks[buyIndex].quantity) {
                        System.out.println("Not enough stocks available!");
                    } else if (buyQty * stocks[buyIndex].price > user.balance) {
                        System.out.println("Insufficient balance!");
                    } else {
                        double cost = buyQty * stocks[buyIndex].price;

                        user.balance -= cost;
                        holdings[buyIndex] += buyQty;
                        stocks[buyIndex].quantity -= buyQty;

                        history.add(new Transaction(
                            stocks[buyIndex].stockName,
                            "BUY", buyQty, stocks[buyIndex].price
                        ));

                        System.out.println("Stock purchased successfully!");
                    }
                    break;

                case 3:
                    System.out.println("\n--- SELL STOCKS ---");

                    for (int i = 0; i < stocks.length; i++) {
                        System.out.println(i + 1 + ". " +
                            stocks[i].stockName + " - Owned: " +
                            holdings[i]);
                    }

                    System.out.print("Select stock: ");
                    int sellChoice = sc.nextInt();

                    if (sellChoice < 1 || sellChoice > stocks.length) {
                        System.out.println("Invalid stock choice!");
                        break;
                    }

                    int sellIndex = sellChoice - 1;

                    System.out.print("Enter quantity: ");
                    int sellQty = sc.nextInt();

                    if (sellQty <= 0) {
                        System.out.println("Invalid quantity!");
                    } else if (sellQty > holdings[sellIndex]) {
                        System.out.println("Insufficient stocks!");
                    } else {
                        double amount =
                            sellQty * stocks[sellIndex].price;

                        user.balance += amount;
                        holdings[sellIndex] -= sellQty;
                        stocks[sellIndex].quantity += sellQty;

                        history.add(new Transaction(
                            stocks[sellIndex].stockName,
                            "SELL", sellQty, stocks[sellIndex].price
                        ));

                        System.out.println("Stock sold successfully!");
                    }
                    break;

                case 4:
                    System.out.println("\n--- MY PORTFOLIO ---");

                    user.displayUser();

                    double portfolioValue = 0;

                    for (int i = 0; i < stocks.length; i++) {
                        double value =
                            holdings[i] * stocks[i].price;

                        portfolioValue += value;

                        System.out.println(
                            stocks[i].stockName + ": " +
                            holdings[i] + " shares | Value: Rs." + value
                        );
                    }

                    System.out.println(
                        "Portfolio Value: Rs." + portfolioValue
                    );

                    System.out.println(
                        "Total Assets: Rs." +
                        (user.balance + portfolioValue)
                    );
                    break;

                case 5:
                    System.out.println("\n--- TRANSACTION HISTORY ---");

                    if (history.isEmpty()) {
                        System.out.println("No transactions yet.");
                    } else {
                        for (Transaction t : history) {
                            t.displayTransaction();
                        }
                    }
                    break;

                case 6:
                    System.out.println("Thank you for using Stock Trading Platform!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
