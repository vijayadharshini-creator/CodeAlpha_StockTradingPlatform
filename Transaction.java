
public class Transaction {
    String stockName;
    String transactionType;
    int quantity;
    double price;

    public Transaction(String stockName, String transactionType, int quantity, double price) {
        this.stockName = stockName;
        this.transactionType = transactionType;
        this.quantity = quantity;
        this.price = price;
    }

    public void displayTransaction() {
        System.out.println("Stock: " + stockName);
        System.out.println("Type: " + transactionType);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price: Rs." + price);
        System.out.println("--------------------");
    }
}
