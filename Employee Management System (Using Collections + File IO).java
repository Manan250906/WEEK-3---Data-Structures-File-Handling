import java.io.*;
import java.util.*;

class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    // Constructor
    public Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    // Convert employee data into file format
    @Override
    public String toString() {
        return id + "," + name + "," + department + "," + salary;
    }

    // Display employee details
    public void display() {
        System.out.println(
            "ID: " + id +
            " | Name: " + name +
            " | Department: " + department +
            " | Salary: " + salary
        );
    }
}

public class EmployeeManagementSystem {

    static ArrayList<Employee> employees = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    static String fileName = "employees.txt";

    // Add Employee
    public static void addEmployee() {

        try {
            System.out.print("Enter Employee ID: ");
            int id = Integer.parseInt(sc.nextLine());

            // Check duplicate ID
            for (Employee e : employees) {
                if (e.getId() == id) {
                    throw new Exception("Employee ID already exists!");
                }
            }

            System.out.print("Enter Employee Name: ");
            String name = sc.nextLine();

            if (name.isEmpty()) {
                throw new Exception("Name cannot be empty!");
            }

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            if (department.isEmpty()) {
                throw new Exception("Department cannot be empty!");
            }

            System.out.print("Enter Salary: ");
            double salary = Double.parseDouble(sc.nextLine());

            if (salary < 0) {
                throw new Exception("Salary cannot be negative!");
            }

            Employee employee =
                new Employee(id, name, department, salary);

            employees.add(employee);

            System.out.println("Employee added successfully!");

        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter numbers correctly.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Display Employees
    public static void displayEmployees() {

        if (employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }

        System.out.println("\n===== Employee List =====");

        for (Employee e : employees) {
            e.display();
        }
    }

    // Search Employee
    public static void searchEmployee() {

        try {
            System.out.print("Enter Employee ID to search: ");
            int id = Integer.parseInt(sc.nextLine());

            for (Employee e : employees) {

                if (e.getId() == id) {
                    System.out.println("\nEmployee Found:");
                    e.display();
                    return;
                }
            }

            System.out.println("Employee not found.");

        } catch (NumberFormatException e) {
            System.out.println("Invalid ID! Please enter a number.");
        }
    }

    // Save employees to file
    public static void saveToFile() {

        try {
            BufferedWriter writer =
                new BufferedWriter(new FileWriter(fileName));

            for (Employee e : employees) {
                writer.write(e.toString());
                writer.newLine();
            }

            writer.close();

            System.out.println("Employee data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error while saving file: "
                    + e.getMessage());
        }
    }

    // Load employees from file
    public static void loadFromFile() {

        try {
            BufferedReader reader =
                new BufferedReader(new FileReader(fileName));

            String line;

            employees.clear();

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 4) {

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    String department = data[2];
                    double salary = Double.parseDouble(data[3]);

                    Employee employee =
                        new Employee(id, name, department, salary);

                    employees.add(employee);
                }
            }

            reader.close();

            System.out.println("Employee data loaded successfully!");

        } catch (FileNotFoundException e) {
            System.out.println("File not found. No previous data available.");

        } catch (IOException e) {
            System.out.println("Error while loading file: "
                    + e.getMessage());

        } catch (NumberFormatException e) {
            System.out.println("Invalid data found in file.");
        }
    }

    // Main Method
    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Save Data to File");
            System.out.println("5. Load Data from File");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            try {

                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addEmployee();
                        break;

                    case 2:
                        displayEmployees();
                        break;

                    case 3:
                        searchEmployee();
                        break;

                    case 4:
                        saveToFile();
                        break;

                    case 5:
                        loadFromFile();
                        break;

                    case 6:
                        System.out.println("Thank you!");
                        sc.close();
                        return;

                    default:
                        System.out.println(
                            "Invalid choice! Please choose 1-6."
                        );
                }

            } catch (NumberFormatException e) {
                System.out.println(
                    "Invalid input! Please enter a number."
                );
            }
        }
    }
}
