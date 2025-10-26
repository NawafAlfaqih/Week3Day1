package org.example;

public class Employee {

    private String id;
    private String name;
    private int salary;

    public Employee () {}

    public Employee (String id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public int getAnnualSalary() {
        return salary * 12;
    }

    public int raisedSalary(int percent) {
        int raise = 0;
        if (percent > 0) {
            System.out.println("raise applied successfully...");
            raise = (int)(salary * (percent / 100.0));
        } else {
            System.out.println("Not a correct percentage, setting default raise of 12% percent...");
            raise = (int)(salary * (12.0 / 100)); //default raise
        }
        return salary + raise;
    }

    public String toString(){

        return "\nEmployee information: "
                +"\n-Name: "+name
                +"\n-ID: "+id
                +"\n-Salary: "+salary;
    }

}
