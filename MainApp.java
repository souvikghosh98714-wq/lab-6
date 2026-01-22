package General;

public class Employee {
    protected int empid;
    private String ename;
    protected double basic;

    public Employee(int empid, String ename, double basic) {
        this.empid = empid;
        this.ename = ename;
        this.basic = basic;
    }

    public double earnings() {
        double da = 0.80 * basic;
        double hra = 0.15 * basic;
        return basic + da + hra;
    }
}
package Marketing;

import General.Employee;

public class Sales extends Employee {

    public Sales(int empid, String ename, double basic) {
        super(empid, ename, basic);
    }

    public double tallowance() {
        return 0.05 * earnings();
    }

    public double totalEarning() {
        return earnings() + tallowance();
    }

    public void display() {
        System.out.println("The emp id of the employee is " + empid);
        System.out.println("The total earning is " + totalEarning());
    }
}
import java.util.Scanner;
import Marketing.Sales;

public class MainApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the employee id and employee name");
        int id = sc.nextInt();
        String name = sc.next();

        System.out.println("Enter the basic salary");
        double basic = sc.nextDouble();

        Sales s = new Sales(id, name, basic);
        s.display();
    }
}
