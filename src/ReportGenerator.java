import java.util.ArrayList;

public class ReportGenerator {

    public static void generateReport(ArrayList<StudentGrade> students) {

        System.out.println("\n===== PERFORMANCE REPORT =====");

        for (StudentGrade student : students) {

            double avg = GradeCalculator.calculateAverage(student.marks);

            String grade = GradeCalculator.getGrade(avg);

            System.out.println("Name: " + student.name);
            System.out.println("Average: " + avg);
            System.out.println("Grade: " + grade);

            System.out.println("----------------------");
        }
    }
}