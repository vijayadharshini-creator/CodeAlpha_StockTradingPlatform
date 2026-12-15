
public class Stock {
    String stockName;
    double price;
    int quantity;

    public Stock(String stockName, double price, int quantity) {
        this.stockName = stockName;
        this.price = price;
        this.quantity = quantity;
    }

    public void displayStock() {
        System.out.println("Stock Name: " + stockName);
        System.out.println("Price: " + price);
        System.out.println("Available Quantity: " + quantity);
    }
}
