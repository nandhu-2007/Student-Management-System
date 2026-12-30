
import java.util.*;
import java.io.*;

// Abstract class
abstract class Student {
    int id;
    String name;
    double grade;

    Student(int id, String name, double grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    abstract void display();
}

// Student class
class RegularStudent extends Student {

    RegularStudent(int id, String name, double grade) {
        super(id, name, grade);
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Grade: " + grade);
    }
}

// Main class
public class Main {

    static ArrayList<Student> students = new ArrayList<>();

    static Scanner sc = new Scanner(System.in);

    // Enrol student
    static void enrol() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        students.add(new RegularStudent(id, name, 0));

        System.out.println("Student enrolled successfully!");
    }

    // Add grade
    static void addGrade() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        for (Student s : students) {
            if (s.id == id) {
                System.out.print("Enter Grade: ");
                s.grade = sc.nextDouble();

                System.out.println("Grade updated!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Search student
    static void search() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        for (Student s : students) {
            if (s.id == id) {
                s.display();
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // Display report
    static void report() {
        for (Student s : students) {
            s.display();
            System.out.println("----------------");
        }
    }

    // Save data
    static void save() {
        try {
            FileWriter fw = new FileWriter("students.txt");

            for (Student s : students) {
                fw.write(s.id + "," + s.name + "," + s.grade + "\n");
            }

            fw.close();

            System.out.println("Data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving data!");
        }
    }

    // Load data
    static void load() {
        try {
            File file = new File("students.txt");

            if (!file.exists()) return;

            Scanner reader = new Scanner(file);

            while (reader.hasNextLine()) {
                String[] data = reader.nextLine().split(",", 3);

                if (data.length == 3) {
                    students.add(new RegularStudent(
                        Integer.parseInt(data[0]),
                        data[1],
                        Double.parseDouble(data[2])
                    ));
                }
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Error loading data!");
        }
    }

    // Main method
    public static void main(String[] args) {

        load();

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Enrol Student");
            System.out.println("2. Add Grade");
            System.out.println("3. Search Student");
            System.out.println("4. Student Report");
            System.out.println("5. Save Data");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    enrol();
                    break;

                case 2:
                    addGrade();
                    break;

                case 3:
                    search();
                    break;

                case 4:
                    report();
                    break;

                case 5:
                    save();
                    break;

                case 6:
                    save();
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}
