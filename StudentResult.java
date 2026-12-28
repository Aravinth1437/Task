import java.util.Scanner;

class Students {
    private int rollNumber;
    private String name;
    private int marks;

    public Students(int rollNumber, String name) {
        this.rollNumber = rollNumber;
        this.name = name;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        }
    }

    public String getGrade() {
        if (marks >= 90) return "A";
        if (marks >= 75) return "B";
        if (marks >= 60) return "C";
        return "Fail";
    }

    public void displayDetails() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + getGrade());
    }
}

public class StudentResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int roll = sc.nextInt();
        sc.nextLine();
        String name = sc.nextLine().trim();
        int marks = sc.nextInt();

        Students s = new Students(roll, name);
        s.setMarks(marks);
        s.displayDetails();
        sc.close();
    }
}
