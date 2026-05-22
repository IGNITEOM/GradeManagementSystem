import java.util.ArrayList;
import java.util.Scanner;

public class GradeManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<StudentGrade> students = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n=== GRADE MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Generate Report");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    double[] marks = new double[5];

                    for (int i = 0; i < 5; i++) {

                        System.out.print("Enter marks for Subject " + (i + 1) + ": ");

                        marks[i] = sc.nextDouble();
                    }

                    sc.nextLine();

                    students.add(new StudentGrade(name, marks));

                    System.out.println("Student Added Successfully!");

                    break;

                case 2:

                    for (StudentGrade student : students) {

                        System.out.println("\nName: " + student.name);

                        for (double mark : student.marks) {
                            System.out.print(mark + " ");
                        }

                        System.out.println();
                    }

                    break;

                case 3:

                    ReportGenerator.generateReport(students);

                    break;

                case 4:

                    System.out.println("Exiting Program...");

                    break;

                default:

                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}