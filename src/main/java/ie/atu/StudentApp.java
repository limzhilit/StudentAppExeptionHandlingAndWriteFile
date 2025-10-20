package ie.atu;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentApp {

    public static void main(String[] args) {

        // initialise student array
        ArrayList<Student> students = new ArrayList<>();

        // scan yser input
        Scanner sc = new Scanner(System.in);
        int numberOfStudents = 0;
        try {
            System.out.println("Insert number of students:");
            numberOfStudents = sc.nextInt();
        } catch (NumberFormatException e) {
            System.out.println("Invalid input" + e.getMessage());
        }
        sc.nextLine();
        System.out.println();

        String name = "";
        String email = "";
        String course = "";
        for (int i = 0; i < numberOfStudents; i++) {
            System.out.println("Insert name:");
            name = sc.nextLine().trim();
            System.out.println("Insert email:");
            email = sc.nextLine().trim().toLowerCase();
            while (isEmailDuplicate(students, email)) {
                System.out.println("Email already exists. Cannot add student.");
                System.out.println("Insert another email:");
                email = sc.nextLine().trim().toLowerCase();
            }
            System.out.println("Insert course:");
            course = sc.nextLine().trim();
            students.add(new Student(name, email, course));
            System.out.println();
        }

        // print student data
        for (Student student : students) {
            System.out.println(student);
        }

        System.out.println("Enter the file name (e.g., student.txt): ");
        String fileName = sc.nextLine().trim();

        try (PrintWriter out = new PrintWriter(new FileWriter(fileName, true)) ) {
            for (Student student : students) {
                out.println(student);
            }
            System.out.println("Saved to: " + fileName);
        } catch (IOException ex) {
            System.out.println("Could not write to file: " + ex.getMessage());
        }

        BufferedReader br = null;
        try {
            FileReader neverUsed = new FileReader("student.txt");
            br = new BufferedReader(neverUsed);
            System.out.println("Content of student.txt:");
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(" - " + line);
            }
        } catch (IOException ex){
            System.out.println("Could not read file: " + ex.getMessage());
        } finally {
            if (br != null) {
                try {
                    br.close();
                } catch (IOException closeEx) {
                    System.out.println("Could not close file: " + closeEx.getMessage());
                }
            }
        }
    }

    // check for duplicate
    public static boolean  isEmailDuplicate(ArrayList<Student> students, String email) {
        for (Student s : students) {
            if (s.getEmail().equals(email)) {
                return true; // Duplicate found
            }
        }
        return false; // No duplicate
    }
}
