import java.util.Scanner;

// ================= STUDENT CLASS =================
class Student {
    int roll;
    String name;
    String course;
    int marks;
    String grade;

    // Constructor to initialize student
    Student(int roll, String name, String course, int marks) {
        this.roll = roll;
        this.name = name;
        this.course = course;
        this.marks = marks;
        this.grade = calculateGrade();   // auto calculate
    }

    // Method to calculate grade
    String calculateGrade() {
        if (marks >= 90) return "A+";
        else if (marks >= 80) return "A";
        else if (marks >= 70) return "B";
        else if (marks >= 60) return "C";
        else if (marks >= 50) return "D";
        else return "F";
    }

    // Display student info
    void display() {
        System.out.println("Roll Number : " + roll);
        System.out.println("Name        : " + name);
        System.out.println("Course      : " + course);
        System.out.println("Marks       : " + marks);
        System.out.println("Grade       : " + grade);
        System.out.println("---------------------------------");
    }
}

// ================= MAIN SYSTEM =================
public class StudentManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many students do you want to enter? ");
        int n = sc.nextInt();
        sc.nextLine();   // clear buffer

        Student[] students = new Student[n];

        // Input Details
        System.out.println("\n=== Enter Student Details ===");
        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter Roll Number: ");
            int roll = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();
            sc.nextLine();

            students[i] = new Student(roll, name, course, marks);
        }

        // Display All Students
        System.out.println("\n\n=== STUDENT RECORDS ===");
        for (int i = 0; i < n; i++) {
            students[i].display();
        }

        sc.close();
    }
}
