import java.util.ArrayList;
import java.util.Scanner;

class Student {

    String name;
    int roll;
    String course;

    public Student(String name, int roll, String course) {
        this.name = name;
        this.roll = roll;
        this.course = course;
    }

    public void display() {
        System.out.println("Roll No: " + roll + ", Name: " + name + ", Course: " + course);
    }
}

public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;
            }

        } while (choice != 5);
    }

    static void addStudent() {

        System.out.print("Enter name: ");
        String name = scanner.nextLine();

        System.out.print("Enter roll number: ");
        int roll = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter course: ");
        String course = scanner.nextLine();

        students.add(new Student(name, roll, course));
        System.out.println("Student added successfully");
    }

    static void viewStudents() {

        for (Student s : students) {
            s.display();
        }
    }

    static void searchStudent() {

        System.out.print("Enter roll number: ");
        int roll = scanner.nextInt();

        for (Student s : students) {
            if (s.roll == roll) {
                s.display();
                return;
            }
        }

        System.out.println("Student not found");
    }

    static void deleteStudent() {

        System.out.print("Enter roll number: ");
        int roll = scanner.nextInt();

        for (Student s : students) {
            if (s.roll == roll) {
                students.remove(s);
                System.out.println("Student deleted successfully");
                return;
            }
        }

        System.out.println("Student not found");
    }
}
