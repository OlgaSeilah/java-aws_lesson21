/*
* 1.Write class Employee with the following public fields:
   +id: int
   +name: String
   +company: String
   +salary: int
   * */

public class Employee {
    private int id;
    private String name;
    private String company;
    private int salary;
    public Employee() {

    }

    public Employee(int id, String name, String company, int salary) {
        this.id = id;
        this.name = name;
        this.company = company;
        this.salary = salary;
    }
    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getCompany() {
        return company;
    }
    public int getSalary() {
        return salary;
    }
}


