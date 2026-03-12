import java.util.IntSummaryStatistics;
import java.util.List;

public class Main {
    static void main() {
        List<Employee> employees = List.of(
                new Employee(1, "John", "Google", 1000),
                new Employee(2, "Seva", "Google", 1200),
                new Employee(3, "Raj", "Apple", 150),
                new Employee(4, "Ravi", "Microsoft", 1000),
                new Employee(5, "Ivan", "Nov", 200),
                new Employee(6, "Petr", "Qwerty", 300)
        );

        displayAverageMinMaxSalary(employees);
        displayAverageSalary(employees, "Google");
        displayEmployeesAvgSalary(employees);
    }

    public static void displayAverageMinMaxSalary(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            System.out.println("List of employees is empty");
            return;
        }

        IntSummaryStatistics statistics = employees.stream()
                .mapToInt(Employee::getSalary)
                .summaryStatistics();

        String averageSal = String.format("%.2f", statistics.getAverage());

        System.out.println(" average salary: " + averageSal);
        System.out.println(" min salary: " + statistics.getMin());
        System.out.println(" max salary: " + statistics.getMax());
    }

    public static void displayAverageSalary(List<Employee> employees, String company) {
        if (employees == null || employees.isEmpty()) {
            System.out.println("List of employees is empty");
            return;
        }

        int avgSalInCompany = employees.stream()
                .filter(e -> e.getCompany().equals(company))
                .mapToInt(Employee::getSalary)
                .sum();
        System.out.println("Average salary in one company: " + (avgSalInCompany / employees.size()));
    }

    public static void displayEmployeesAvgSalary(List<Employee> employees) {
        double average = employees.stream()
                .mapToInt(Employee::getSalary).average().orElse(0);

        employees.stream()
                .filter(e -> e.getSalary() >= average)
                .map(employee -> new EmployeeNameSalary(employee.getName(), employee.getSalary()))
                .forEach(System.out::println);
    }
}
