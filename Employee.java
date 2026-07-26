class Employee {

    private String name;
    private String department;
    private double basicSalary;

    private static int totalEmployees = 0;

    private static final double HRA_RATE = 0.20;
    private static final double DA_RATE = 0.15;
    private static final double TAX_RATE = 0.10;
    private static final double PF_RATE = 0.12;

    public Employee(String name, String department, double basicSalary) {
        this.name = name;
        this.department = department;
        this.basicSalary = basicSalary;
        totalEmployees++;
    }

    public double calculateGross() {
        return basicSalary + (basicSalary * HRA_RATE) + (basicSalary * DA_RATE);
    }

    public double calculateDeductions() {
        return (basicSalary * TAX_RATE) + (basicSalary * PF_RATE);
    }

    public void printPayslip() {

        double gross = calculateGross();
        double deductions = calculateDeductions();
        double net = gross - deductions;

        System.out.println("Name  : " + name + "  |  Dept: " + department);
        System.out.println("Gross : Rs." + gross);
        System.out.println("Deduc : Rs." + deductions);
        System.out.println("Net   : Rs." + net);
        System.out.println("-----------------------------");
    }

    public static int getTotalEmployees() {
        return totalEmployees;
    }
}

public class SalaryApp {

    public static void main(String[] args) {

        Employee emp1 = new Employee(
                "Riya Sharma",
                "Engineering",
                35000);

        Employee emp2 = new Employee(
                "Arjun Mehta",
                "Marketing",
                28000);

        emp1.printPayslip();
        emp2.printPayslip();

        System.out.println("Total Employees : " + Employee.getTotalEmployees());
    }
}
