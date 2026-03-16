import java.util.ArrayList;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    static void main() {
        List<Employee> employees = List.of(
                new Employee(1, "John", "Google", 1000),
                new Employee(2, "Seva", "Google", 1200),
                new Employee(3, "Raj", "Apple", 150),
                new Employee(4, "Ravi", "Microsoft", 1000),
                new Employee(5, "Ivan", "Nov", 200),
                new Employee(6, "Petr", "Qwerty", 300),
                new Employee(7, "Petr", "Qwerty", 300),
                new Employee(8, "Petr", "Qwerty", 300),
                new Employee(9, "Petr", "Qwerty", 300),
                new Employee(10, "Petr", "Qwerty", 300),
                new Employee(11, "Seva", "Google", 1200),
                new Employee(12, "Igor", "Google", 1200),
                new Employee(13, "Seva", "Google", 1200),
                new Employee(14, "Seva", "Microsoft", 1200)
        );

        displayAverageMinMaxSalary(employees);
        displayAverageSalary(employees, "Google");
        displayEmployeesAvgSalary(employees);

        System.out.println("====================================================================================================");
        displayBiggestCompanies(employees);
        displayAverageSalaryReduce(employees, "Google");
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

    private static void displayEmployeesAvgSalaryCircle(List<Employee> emps) {
        if (emps == null || emps.isEmpty()) return;

        double avg;

        double sum = 0;
        int count = 0;

        for (Employee e : emps) {
            if (e != null) {
                sum += e.getSalary();
                count++;
            }
        }
        if (count == 0) return;
        avg = sum / count;


        for (Employee e : emps) {
            if (e != null && e.getSalary() > avg) {
                System.out.println(e);
            }
        }

    }

    //- displays out only company names with the most amount of employees
    static void displayBiggestCompanies(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) return;

        Map<String, List<Employee>> empMap = employees.stream()
                .collect(Collectors.toMap(
                        emp -> emp.getCompany(),
                        emp -> new ArrayList(List.of(emp)),
                        (list1, list2) -> {
                            list1.addAll(list2);
                            return list1;
                        })
                );

        int maxEmpCount = empMap.values().stream()
                .mapToInt(
                        List::size
                )
                .max()
                .orElse(-1);

        empMap.entrySet().stream()
                .filter(
                        e -> e.getValue().size() == maxEmpCount
                )
                .forEach(e -> System.out.printf(" Company %s has %d employees\n", e.getKey(), e.getValue().size()));
    }

    public static void displayAverageSalaryReduce(List<Employee> employees, String company) {
        if (employees == null || employees.isEmpty()) {
            System.out.println("List of employees is empty");
            return;
        }

        long countOfEmployees = employees.stream()
                .filter(e -> e.getCompany().equals(company))
                .count();

        long avgSalary = employees.stream()
                .filter(e -> e.getCompany().equals(company))
                .mapToLong(
                        Employee::getSalary
                )
                .reduce(
                        0L, (employee, employee2) -> (employee + employee2)
                );
        System.out.println("Average salary in one company: " + avgSalary / countOfEmployees);

    }


}
