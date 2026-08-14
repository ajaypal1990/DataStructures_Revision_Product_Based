package DataStructure.oops;

import javax.print.DocFlavor;

public class FourPillarExample {
    public static void main(String[] args) {

    }
}


abstract class BankAccount{
    private String accNumber;
    private double balance;

    public BankAccount(double balance, String accNumber) {
        this.balance = balance;
        this.accNumber = accNumber;
    }

    public String getAccNumber() {
        return accNumber;
    }

    public void setAccNumber(String accNumber) {
        this.accNumber = accNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    //Abstraction
    abstract void withDraw(double amount);

    public void deposit(double amount){
        if (amount>0){
            balance=balance+amount;
            System.out.println("Deposited: "+amount);
        }
    }
}
