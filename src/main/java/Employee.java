public class Employee implements Organization{
    public String name;
    public double salary;

    public Employee(String name, double salary){
        this.name = name;
        this.salary = salary;
    }

    @Override
    public double getSalaries() {
        System.out.println(
                "<Employee name=\"" + name + "\" salary=\"" + salary + "\" />"
        );        return salary;
    }
}
