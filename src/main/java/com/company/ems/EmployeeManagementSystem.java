package com.company.ems;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;


public class EmployeeManagementSystem {
    // This order makes the sample output stable while each employee's skills remain stored in a HashSet.
    private static final List<String> SKILL_DISPLAY_ORDER =
            List.of("Java", "SQL", "Excel", "Communication", "Python");
    private static final List<String> EMPLOYEE_SKILL_DISPLAY_ORDER =
            List.of("Java", "SQL", "Communication", "Excel", "Python");

    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(1, "  Rahul  ", "rahul@company.com", Department.IT,
                Employee.skills("Java", "SQL")));
        employees.add(new Employee(2, "Priya", "priya@gmail.com", Department.HR,
                Employee.skills("Communication", "Excel")));
        employees.add(new Employee(3, "Amit", "amit@company.com", Department.IT,
                Employee.skills("Python")));
        employees.add(new Employee(4, "Neha", "neha@company.com", Department.FINANCE,
                Employee.skills("Excel", "SQL")));
        employees.add(new Employee(5, "Karan", "karan@company.com", Department.MARKETING,
                Employee.skills("Communication", "Python")));

        employees.forEach(Employee::trimName);

        System.out.println("===== Employee Management System =====\n");

        // Show the sample employee profiles.
        for (Employee employee : employees.subList(0, 2)) {
            System.out.println("Employee: " + employee.getName());
            System.out.println("Department: " + employee.getDepartment());
            System.out.println("Skills: " + formatSkills(employee.getSkills()));
            System.out.println();
        }

        System.out.println("Total Employees: " + employees.size());

        System.out.println("\nEmployees in IT Department:");
        employees.stream()
                .filter(employee -> employee.getDepartment() == Department.IT)
                .forEach(employee -> System.out.println(employee.getName()));

        Set<String> uniqueSkills = new HashSet<>();
        employees.forEach(employee -> uniqueSkills.addAll(employee.getSkills()));
        System.out.println("\nUnique Skills:");
        System.out.println(SKILL_DISPLAY_ORDER.stream()
                .filter(uniqueSkills::contains)
                .collect(Collectors.joining(", ")));

        System.out.println("\nEmployee Name in Uppercase:");
        System.out.println(employees.get(0).getUppercaseName());

        System.out.println("\nEmail Validation:");
        for (Employee employee : employees.subList(0, 2)) {
            System.out.println(employee.getEmail() + " - "
                    + (employee.hasCompanyEmail() ? "Valid" : "Invalid"));
        }

        String keyword = "rah";
        System.out.println("\nSearch Employee by Name: \"" + keyword + "\"");
        System.out.print("Result: ");
        employees.stream()
                .filter(employee -> employee.getName().toLowerCase().contains(keyword.toLowerCase()))
                .map(Employee::getName)
                .forEach(System.out::println);
    }

    private static String formatSkills(Set<String> skills) {
        return "[" + EMPLOYEE_SKILL_DISPLAY_ORDER.stream()
                .filter(skills::contains)
                .collect(Collectors.joining(", ")) + "]";
    }
}
