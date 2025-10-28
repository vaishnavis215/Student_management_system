package ui;
import dao.StudentDAO;
import model.Student;
import java.util.*;

public class MainApp {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        Scanner sc = new Scanner(System.in);
        int choice = -1;

        do {
            System.out.println("\n=== Student Management System ===");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine().trim();
                    System.out.print("Enter email: ");
                    String email = sc.nextLine().trim();
                    System.out.print("Enter course: ");
                    String course = sc.nextLine().trim();
                    System.out.print("Enter age: ");
                    int age = Integer.parseInt(sc.nextLine().trim());
                    dao.addStudent(new Student(name, email, course, age));
                    break;

                case 2:
                    List<Student> students = dao.getAllStudents();
                    System.out.println("\nID | Name | Email | Course | Age");
                    for (Student s : students) System.out.println(s);
                    break;

                case 3:
                    System.out.print("Enter ID to delete: ");
                    int id = Integer.parseInt(sc.nextLine().trim());
                    dao.deleteStudent(id);
                    break;

                case 4:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 4);

        sc.close();
    }
}
