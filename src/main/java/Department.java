import java.util.ArrayList;

public class Department implements Organization {
    public String name;
    public ArrayList<Organization> children = new ArrayList<>(); // children are Departments and Employees

    public Department(String name){
        this.name = name;
    }

    public void add(Organization org){
        children.add(org);
    }


    @Override
    public double getSalaries() {
        System.out.println("<Department name=\"" + name + "\">");

        double totalSalary = 0;
        for(Organization org: children){
            totalSalary += org.getSalaries();
        }
        System.out.println("</Department>");
        return totalSalary;
    }
}
