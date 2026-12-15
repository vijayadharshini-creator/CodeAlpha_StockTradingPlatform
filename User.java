
public class User {
    String userName;
    double balance;

    public User(String userName, double balance) {
        this.userName = userName;
        this.balance = balance;
    }

    public void displayUser() {
        System.out.println("User Name: " + userName);
        System.out.println("Available Balance: Rs." + balance);
    }
}
