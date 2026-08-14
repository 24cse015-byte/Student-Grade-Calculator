import java.util.Scanner;

public class GradeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter Tamil mark: ");
        int tamil = sc.nextInt();

        System.out.print("Enter English mark: ");
        int english = sc.nextInt();

        System.out.print("Enter Maths mark: ");
        int maths = sc.nextInt();

        System.out.print("Enter Science mark: ");
        int science = sc.nextInt();

        System.out.print("Enter Computer mark: ");
        int computer = sc.nextInt();

        int total = tamil + english + maths + science + computer;

        double average = total / 5.0;

        String grade;

        if (average >= 90) {
            grade = "A+";
        } else if (average >= 80) {
            grade = "A";
        } else if (average >= 70) {
            grade = "B";
        } else if (average >= 60) {
            grade = "C";
        } else if (average >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        System.out.println("\n----- Student Result -----");
        System.out.println("Name    : " + name);
        System.out.println("Total   : " + total);
        System.out.println("Average : " + average);
        System.out.println("Grade   : " + grade);

        sc.close();
    }
}