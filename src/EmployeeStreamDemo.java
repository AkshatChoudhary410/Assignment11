import java.util.*;
import java.util.stream.Collectors;

public class EmployeeStreamDemo {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Akshat", "IT", 60000),
                new Employee(2, "Rahul", "Finance", 45000),
                new Employee(3, "Avi", "IT", 70000),
                new Employee(4, "Dev", "HR", 40000),
                new Employee(5, "Era", "Finance", 80000)
        );

        List<Employee> highEarners = employees.stream()
                .filter(emp -> emp.getSalary() > 50000)
                .collect(Collectors.toList());
        System.out.println("Employees with salary > 50000: " +
                highEarners.stream().map(Employee::getName).collect(Collectors.joining(", ")));

        List<String> upperCaseNames = employees.stream()
                .map(emp -> emp.getName().toUpperCase())
                .collect(Collectors.toList());
        System.out.println("Names in uppercase: " + upperCaseNames);

        Map<String, List<Employee>> groupedByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println("Grouped by department:");
        groupedByDept.forEach((dept, emps) ->
                System.out.println(dept + " → " +
                        emps.stream().map(Employee::getName).collect(Collectors.toList()))
        );

        List<Employee> sortedBySalaryDesc = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .collect(Collectors.toList());
        System.out.println("Sorted by salary (desc): " +
                sortedBySalaryDesc.stream().map(Employee::getName).collect(Collectors.joining(", ")));

        double avgSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);
        System.out.println("Average salary: " + avgSalary);

        Optional<Employee> firstEmp = employees.stream().findFirst();
        System.out.println("First employee: " + firstEmp.map(Employee::getName).orElse("No employee"));

        BonusCalculator bonusCalc = salary -> salary * 1.10;

        System.out.println("Bonus salaries:");
        employees.forEach(emp -> {
            double newSalary = bonusCalc.calculate(emp.getSalary());
            System.out.println(emp.getName() + ": Rs." + newSalary);
        });
    }
}
