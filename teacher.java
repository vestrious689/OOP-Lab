import java.util.Scanner;

public class teacher {
    public static void main(String[] args) {
        Scanner details = new Scanner(System.in);

        System.out.println("Enter the name of the student:");
        String studentName = details.nextLine();

        System.out.println("Enter students roll number");
        int rollnumber = details.nextInt();

        System.out.println("Enter students age");
        int studentAge = details.nextInt();

        System.out.println("Enter students marks in maths");
        int mathsMarks = details.nextInt();

        System.out.println("Enter students marks in Physics");
        int physicsMarks = details.nextInt();

        System.out.println("Enter students marks in Java");
        int javaMarks = details.nextInt();

        System.out.println("Student Name: " + studentName);
        System.out.println("Roll Number: " + rollnumber);
        System.out.println("Student Age: " + studentAge);
        System.out.println("Maths Marks: " + mathsMarks);
        System.out.println("Physics Marks: " + physicsMarks);
        System.out.println("Java Marks: " + javaMarks);

        int t_marks = javaMarks + physicsMarks + mathsMarks;
        System.out.println("The total Marks is " + t_marks);

        double percentage = (t_marks / 300.0) * 100;
        System.out.println("Percentage: " + percentage + "%");

        if (mathsMarks >= 35 && physicsMarks >= 35 && javaMarks >= 35) {
            System.out.println("Result: Pass");
        } else {
            System.out.println("Result: Fail");
        }
    }
}
