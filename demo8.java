package day8;

import java.util.Scanner;

class demo8 {

    String name;
    String department;
    int salary;

    demo8(String name, String department, int salary) {

        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String toString() {

        return name + " - " + department + " - " + salary;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter employee name: ");
        String name = sc.nextLine();

        System.out.print("Enter department: ");
        String department = sc.nextLine();

        System.out.print("Enter salary: ");
        int salary = sc.nextInt();

        demo8 e = new demo8(name, department, salary);

        System.out.println("Employee Details:");
        System.out.println(e);
    }
}