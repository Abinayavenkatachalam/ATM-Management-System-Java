public class Main {
    
    public static void main(String[] args) {
        UserAccount user = new UserAccount();
        ATM atm = new ATM(user);
        atm.start();
    }
}


