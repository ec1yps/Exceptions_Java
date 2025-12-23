public class BankAccount {
    private String owner;
    private double balance;

    public BankAccount(String owner, double balance) throws InvalidAccountExeption {
        if(owner == null || owner.trim().isEmpty()) 
            throw new InvalidAccountExeption("Имя влядельца обязательно!");
        
        this.owner = owner;
        this.balance = balance;
    }    

    public void withdraw(double amount) throws InvalidAccountExeption {
        if (amount <= 0)
            throw new IllegalArgumentException("Сумма должна быть больше нуля!");
        if (amount > balance)
            throw new InvalidAccountExeption("Недостаточно средств на счете!");
    
        balance -= amount;
    }
}
