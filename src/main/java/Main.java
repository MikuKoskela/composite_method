import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args){
        List<Department> allDepartments = new ArrayList<>();
        List<Employee> employees = new ArrayList<>();
        Random random = new Random();


        // Marketing
        Department marketing = new Department("Marketing");
        Department digitalMarketing = new Department("Digital Marketing");
        Department brandMarketing = new Department("Brand Marketing");
        marketing.add(digitalMarketing);
        marketing.add(brandMarketing);

        // Logistics
        Department logistics = new Department("Logistics");
        Department inboundLogistics = new Department("Inbound Logistics");
        Department outboundLogistics = new Department("Outbound Logistics");
        logistics.add(inboundLogistics);
        logistics.add(outboundLogistics);

        // Accounting
        Department accounting = new Department("Accounting");
        Department taxAccounting = new Department("Tax Accounting");
        Department costAccounting = new Department("Cost Accounting");
        accounting.add(taxAccounting);
        accounting.add(costAccounting);

        // Add top level departments
        Department company = new Department("Company");
        company.add(marketing);
        company.add(logistics);
        company.add(accounting);

        // All Departments saved to list
        allDepartments.add(marketing);
        allDepartments.add(digitalMarketing);
        allDepartments.add(brandMarketing);
        allDepartments.add(logistics);
        allDepartments.add(inboundLogistics);
        allDepartments.add(outboundLogistics);
        allDepartments.add(accounting);
        allDepartments.add(taxAccounting);
        allDepartments.add(costAccounting);

        // Names for employees
        String[] firstNames = {"Alice","Bob","Charlie","Diana","Ethan","Fiona",
                "George","Hannah","Ian","Julia","Kevin","Laura",
                "Mike","Nina","Oscar","Paula","Quentin","Rachel",
                "Steve","Tina"};

        // Create 20 employees with random salaries
        for (int i = 0; i < 20; i++) {
            String name = firstNames[i];
            double salary = 30000 + random.nextInt(50001); // $30k - $80k
            Employee employee = new Employee(name, salary);

            // Add employees to departments
            Department dept = allDepartments.get(i % allDepartments.size());
            dept.add(employee);
        }


        // Display
        System.out.println(" ");
        System.out.println("=== Marketing Departments ===");
        double marketingSalary = marketing.getSalaries();
        System.out.println("Total Marketing Salary: " + marketingSalary);

        System.out.println("\n=== Logistics Departments ===");
        double logisticsSalary = logistics.getSalaries();
        System.out.println("Total Logistics Salary: " + logisticsSalary);

        System.out.println("\n=== Accounting Departments ===");
        double accountingSalary = accounting.getSalaries();
        System.out.println("Total Accounting Salary: " + accountingSalary );

        System.out.println("\n=== All Departments ===");
        System.out.println("Total Organization Salary: " + company.getSalaries());
    }
}

