package org.example;

public class Account {

    private String id;
    private String name;
    private int balance = 0;

    public Account() {}

    public Account(String id, String name) {
        this.id = id;
        this.name = name;
    }
    public Account(String id, String name, int balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public String getName(){
        return name;
    }

    public String getId(){
        return id;
    }

    public int getBalance(){
        return balance;
    }

    public void setName(String name){
        this.name = name;
    }

    public void setId(String id){
        this.id = id;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }

    //add money to account
    public int credit(int amount) {

        if(depositCheck(amount)) {
            balance += amount;
            System.out.println(amount + " Was added successfully to account ID -> "+ id);
        }

        return balance;
    }

    public boolean depositCheck(int amount) {

        if (amount <= 0) {
            System.out.println("The Amount Entered was not correct, try Again.");
            return false;
        }

        return true;
    }

    //Withdraw money from account
    public int debit(int amount) {

        if(withdrawCheck(amount)) {
            balance -= amount;
            System.out.println(amount + " Was Withdrawn successfully from account ID -> " +id);
        }

        return balance;
    }

    private boolean withdrawCheck(int amount) {

        if(amount > balance) {
            System.out.println("Balance is not sufficient, The amount is bigger than the available balance");
            return false;
        }
        else if(amount <= 0) {
            System.out.println("The Amount Entered was not correct, try Again.");
            return false;
        }
        return true;
    }

    public int transferTo(Account anotherAccount, int amount) {

        if(anotherAccount.depositCheck(amount) && withdrawCheck(amount)) {
            debit(amount);
            anotherAccount.credit(amount);
            System.out.println(amount+ " was Transferred from -> name: "+name+", ID: "+id);
            System.out.println("to -> name: "+anotherAccount.getName()+", ID: "+anotherAccount.getId()+" successfully");
        }
        return balance;
    }

    public String toString(){

        return "Account information: "
                +"\n-Name: "+name
                +"\n-ID: "+id
                +"\n-Balance: "+balance;
    }

}
