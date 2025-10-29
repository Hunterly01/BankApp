public class Account {
    private int balance;
    private String name;
    private String pin;


    public Account(String firstName, String lastName, String pin, int amount, int accountNumber) {
         this.name = firstName + " " + lastName;
         this.balance = amount;
         this.pin = pin;

    }



    public int getBalance(String pin) {
        validate(pin);
        return balance;
    }

    private void validate(String pin) {
        if (pin != this.pin) {
            throw new InvalidPinException("invalid pin");
        }
    }

    public void deposit(int amount) {
        if (isValid(amount))throw new InvalidAmountException("Invalid amount, amount must be greater than 0");
        balance += amount;
    }

    private boolean isValid(int amount) {
        return amount < 0;
    }

    public void withdraw(int amount, String pin) {
        validate(pin);
        valid(amount);
        balance = balance - amount;
    }

    private void valid(int amount) {
        if (amount > balance) throw new ThiefExceptions("insufficient balance");

    }

    public String getName() {
        return name;
    }
}
