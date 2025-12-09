import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        EmployeeDAO employeeDAO = new EmployeeDAO();

        while (true) {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 5.");
                continue;
            }

            switch (choice) {
                case 1:
                    addEmployee(scanner, employeeDAO);
                    break;
                case 2:
                    viewAllEmployees(employeeDAO);
                    break;
                case 3:
                    updateEmployee(scanner, employeeDAO);
                    break;
                case 4:
                    deleteEmployee(scanner, employeeDAO);
                    break;
                case 5:
                    System.out.println("Exiting... Goodbye!");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void addEmployee(Scanner scanner, EmployeeDAO employeeDAO) {
        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter salary: ");
        double salary;
        try {
            salary = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid salary. Operation cancelled.");
            return;
        }

        System.out.print("Enter department: ");
        String department = scanner.nextLine();

        Employee emp = new Employee(name, email, salary, department);
        employeeDAO.addEmployee(emp);
    }

    private static void viewAllEmployees(EmployeeDAO employeeDAO) {
        List<Employee> employees = employeeDAO.getAllEmployees();
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            System.out.println("\n----- Employee List -----");
            for (Employee emp : employees) {
                System.out.println(emp);
            }
        }
    }

    private static void updateEmployee(Scanner scanner, EmployeeDAO employeeDAO) {
        System.out.print("Enter employee ID to update: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID. Operation cancelled.");
            return;
        }

        System.out.print("Enter new name: ");
        String name = scanner.nextLine();

        System.out.print("Enter new email: ");
        String email = scanner.nextLine();

        System.out.print("Enter new salary: ");
        double salary;
        try {
            salary = Double.parseDouble(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid salary. Operation cancelled.");
            return;
        }

        System.out.print("Enter new department: ");
        String department = scanner.nextLine();

        Employee emp = new Employee(id, name, email, salary, department);
        employeeDAO.updateEmployee(emp);
    }

    private static void deleteEmployee(Scanner scanner, EmployeeDAO employeeDAO) {
        System.out.print("Enter employee ID to delete: ");
        int id;
        try {
            id = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID. Operation cancelled.");
            return;
        }

        employeeDAO.deleteEmployee(id);
    }
}
