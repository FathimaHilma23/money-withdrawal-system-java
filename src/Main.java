public class Main {

    public static void main(String[] args) {

        // Create bank account object
        BankAccount account = new BankAccount("Fathima", 5000);

        // Create ATM object
        ATM atm = new ATM(account);

        // Start system
        atm.showMenu();
    }
}
