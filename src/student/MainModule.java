package student;

import java.util.Scanner;

public class MainModule {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Student ID:");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.println("Enter Student Name:");
        String name = sc.nextLine();

        System.out.println("Enter marks in Math, Science, and English:");
        int math = sc.nextInt();
        int science = sc.nextInt();
        int english = sc.nextInt();

        // Create objects for each module
        StudentModule student = new StudentModule(id, name);
        MarksModule marks = new MarksModule(math, science, english);
        ResultModule result = new ResultModule();

        // Display final result
        result.displayResult(student, marks);

        sc.close();
    }
}
