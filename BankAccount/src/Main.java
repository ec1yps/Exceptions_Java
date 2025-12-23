 void main() {
    for(int i = 0; i < 3; i++){
        try {
            BankAccount bob = new BankAccount("Bob", 532);
            bob.withdraw(467);
            if (i == 0) 
                bob.withdraw(-3);
            if (i == 1) 
                new BankAccount("", 345);
            if (i == 2) 
                bob.withdraw(533);
                
        } catch (InvalidAccountExeption ex) {
            System.out.println("ERROR:" + ex.getMessage());
        } catch (IllegalArgumentException ex) {
            System.out.println("ERROR:" + ex.getMessage());
        }
    }
}
