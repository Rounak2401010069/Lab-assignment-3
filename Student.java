package model;

public class Student {
    private Integer rollNo; // wrapper usage
    private String name;
    private String email;
    private String course;
    private Double marks; // wrapper usage
    private char grade;

    public Student(Integer rollNo, String name, String email, String course, Double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.email = email;
        this.course = course;
        this.marks = marks;
        calculateGrade();
    }

    public Integer getRollNo() { return rollNo; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCourse() { return course; }
    public Double getMarks() { return marks; }

    public void calculateGrade() {
        double m = (marks != null) ? marks.doubleValue() : 0.0;
        if (m >= 90) grade = 'A';
        else if (m >= 75) grade = 'B';
        else if (m >= 60) grade = 'C';
        else grade = 'D';
    }

    public void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
        System.out.println();
    }
}
