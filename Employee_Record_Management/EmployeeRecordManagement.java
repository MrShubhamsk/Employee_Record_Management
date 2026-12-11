import java.util.*;

/**
 * Syntecxhub Task 3 - Project 1
 * Employee Record Management using List, Set and Map.
 */
public class EmployeeRecordManagement {
    static class Employee {
        private final int id;
        private String name;
        private String department;
        private double salary;

        Employee(int id, String name, String department, double salary) {
            this.id = id;
            this.name = name;
            this.department = department;
            this.salary = salary;
        }

        int getId() { return id; }
        void setName(String name) { this.name = name; }
        void setDepartment(String department) { this.department = department; }
        void setSalary(double salary) { this.salary = salary; }

        public String toString() {
            return String.format("ID: %d | Name: %s | Department: %s | Salary: %.2f",
                    id, name, department, salary);
        }
    }

    private static final Scanner sc = new Scanner(System.in);
    private static final List<Employee> employees = new ArrayList<>();
    private static final Set<Integer> employeeIds = new HashSet<>();
    private static final Map<Integer, Employee> employeeMap = new HashMap<>();

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Please enter a valid whole number."); }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                double value = Double.parseDouble(sc.nextLine().trim());
                if (value >= 0) return value;
                System.out.println("Value cannot be negative.");
            } catch (NumberFormatException e) { System.out.println("Please enter a valid amount."); }
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = sc.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }

    private static void addEmployee() {
        int id = readInt("Enter employee ID: ");
        if (employeeIds.contains(id)) {
            System.out.println("An employee with this ID already exists.");
            return;
        }
        String name = readText("Enter employee name: ");
        String department = readText("Enter department: ");
        double salary = readDouble("Enter salary: ");

        Employee employee = new Employee(id, name, department, salary);
        employees.add(employee);
        employeeIds.add(id);
        employeeMap.put(id, employee);
        System.out.println("Employee added successfully.");
    }

    private static void updateEmployee() {
        int id = readInt("Enter employee ID to update: ");
        Employee employee = employeeMap.get(id);
        if (employee == null) {
            System.out.println("Employee not found.");
            return;
        }
        employee.setName(readText("Enter new name: "));
        employee.setDepartment(readText("Enter new department: "));
        employee.setSalary(readDouble("Enter new salary: "));
        System.out.println("Employee updated successfully.");
    }

    private static void deleteEmployee() {
        int id = readInt("Enter employee ID to delete: ");
        Employee employee = employeeMap.remove(id);
        if (employee == null) {
            System.out.println("Employee not found.");
            return;
        }
        employees.remove(employee);
        employeeIds.remove(id);
        System.out.println("Employee deleted successfully.");
    }

    private static void searchEmployee() {
        int id = readInt("Enter employee ID to search: ");
        Employee employee = employeeMap.get(id);
        System.out.println(employee == null ? "Employee not found." : employee);
    }

    private static void displayEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employee records available.");
            return;
        }
        System.out.println("\n--- Employee Records ---");
        for (Employee employee : employees) System.out.println(employee);
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== EMPLOYEE RECORD MANAGEMENT =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. Search Employee");
            System.out.println("5. Display All Employees");
            System.out.println("0. Exit");
            int choice = readInt("Enter choice: ");

            switch (choice) {
                case 1: addEmployee(); break;
                case 2: updateEmployee(); break;
                case 3: deleteEmployee(); break;
                case 4: searchEmployee(); break;
                case 5: displayEmployees(); break;
                case 0: System.out.println("Thank you for using the system."); return;
                default: System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
