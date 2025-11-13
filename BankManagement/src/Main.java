import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.printf("Hello and welcome!");

    }
}

class Account{
    private int id;
    private String name;

    protected Account(int id,String name){
        this.id = id;
        this.name = name;
    }

}class SavingsAccount extends Account{
    private double balance;
    protected SavingsAccount(int id, String name,double balance){
        super(id,name);
        this.balance = balance;
    }
    protected void creditAmount(double amount){
        this.balance += amount;
    }

}
class CurrentAccount extends Account{
    private double balance;
    public CurrentAccount(int id,String name,double balance){
        super(id,name);
        this.balance = balance;
    }
}

class AccountManger{
    protected static int id = 1;
}class SavingsAccountManager extends AccountManger{
    ArrayList<SavingsAccount> savingsList= new ArrayList<>();
    protected void createSavingsAccount(String name){
        SavingsAccount account = new SavingsAccount(id,name,0);
    }
    protected void creditAmount (SavingsAccount sav){

    }
}
class CurrentAccountManager extends AccountManger{
    ArrayList<CurrentAccount> currentList = new ArrayList<>();
}