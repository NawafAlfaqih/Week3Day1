package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        // Account Class
        System.out.println("------------------- Account Class -------------------");

        Account a1 = new Account("516008608612532", "Ahmad Ali", 2000);
        Account a2 = new Account("506008608605549", "Ibrahim Khaled");
        Account a3 = new Account();

        a3.setName("Majed Hassan");
        a3.setId("506008608602037");
        a3.setBalance(10000);

        System.out.println("Object a1's ID value: "+a1.getId());
        System.out.println("Object a2's Name value: "+a2.getName());
        System.out.println("Object a3's Balance value: "+a3.getBalance());

        System.out.print("Enter credit deposit amount for a1 -> ");
        int creditTest = input.nextInt();
        a1.credit(creditTest);
        System.out.println("a1's balance: "+ a1.getBalance());

        System.out.print("Enter debit withdraw amount for a3 -> ");
        int debitTest = input.nextInt();
        a3.debit(debitTest);
        System.out.println("a3's balance: "+ a3.getBalance());

        System.out.print("Enter transfer amount from a3 to a2 -> ");
        int transferTest = input.nextInt();
        a3.transferTo(a2,transferTest);
        System.out.println("a3's balance: "+ a3.getBalance());
        System.out.println("a2's balance: "+ a2.getBalance());

        //using toString()
        System.out.println(a1);
        System.out.println(a2);
        System.out.println(a3);


        //Employee Class
        System.out.println("------------------------------------------------------");
        System.out.println("------------------- Employee Class -------------------");

        Employee e1 = new Employee("1122334455", "Ali", 7500);
        Employee e2 = new Employee("1093431695", "Faisal", 10000);
        Employee e3 = new Employee();

        e3.setId("1212121212");
        e3.setName("Abdullah");
        e3.setSalary(5750);

        System.out.println("Object e1's ID value: "+e1.getId());
        System.out.println("Object e2's Name value: "+e2.getName());
        System.out.println("Object e3's Balance value: "+e3.getSalary());

        System.out.println(e1.getName()+"'s Annual Salary: "+e1.getAnnualSalary());

        System.out.print("Enter the salary raise percentage for "+ e3.getName()+": ");
        int percent = input.nextInt();
        int raisedSalary = e3.raisedSalary(percent);
        System.out.println("The salary "+e3.getSalary()+" after raise "+percent+"% -> "+ raisedSalary);

        //using toString()
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);


    }
}