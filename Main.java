import java.util.Scanner;
import model.Student;
import service.StudentManager;
import exceptions.StudentNotFoundException;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager sm = new StudentManager();

        System.out.println("===== Student Management (Exception & Thread Demo) =====");

        while (true) {
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Update Student");
            System.out.println("4. Search Student");
            System.out.println("5. View All Students");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");
            String ch = sc.nextLine().trim();

            try {
                switch (ch) {
                    case "1": {
                        try {
                            System.out.print("Enter Roll No (Integer): ");
                            Integer roll = Integer.valueOf(sc.nextLine().trim()); // wrapper conversion
                            System.out.print("Enter Name: ");
                            String name = sc.nextLine().trim();
                            System.out.print("Enter Email: ");
                            String email = sc.nextLine().trim();
                            System.out.print("Enter Course: ");
                            String course = sc.nextLine().trim();
                            System.out.print("Enter Marks: ");
                            Double marks = Double.valueOf(sc.nextLine().trim()); // wrapper conversion

                            // validation
                            if (name.isEmpty() || course.isEmpty()) {
                                System.out.println("Name or course cannot be empty.\n");
                                break;
                            }
                            if (marks < 0 || marks > 100) {
                                System.out.println("Invalid input. Marks should be between 0 and 100.\n");
                                break;
                            }
                            Student s = new Student(roll, name, email, course, marks);
                            sm.addStudent(s);
                        } catch (NumberFormatException nfe) {
                            System.out.println("Invalid number format. Please enter valid integers/doubles.\n");
                        }
                        break;
                    }
                    case "2": {
                        try {
                            System.out.print("Enter Roll No to delete: ");
                            Integer r = Integer.valueOf(sc.nextLine().trim());
                            sm.deleteStudent(r);
                        } catch (NumberFormatException nfe) {
                            System.out.println("Invalid roll number format.\n");
                        } catch (StudentNotFoundException snfe) {
                            System.out.println(snfe.getMessage() + "\n");
                        }
                        break;
                    }
                    case "3": {
                        try {
                            System.out.print("Enter Roll No to update: ");
                            Integer ur = Integer.valueOf(sc.nextLine().trim());
                            System.out.print("Enter New Name: ");
                            String un = sc.nextLine().trim();
                            System.out.print("Enter New Email: ");
                            String ue = sc.nextLine().trim();
                            System.out.print("Enter New Course: ");
                            String uc = sc.nextLine().trim();
                            System.out.print("Enter New Marks: ");
                            Double um = Double.valueOf(sc.nextLine().trim());

                            if (un.isEmpty() || uc.isEmpty()) {
                                System.out.println("Name or course cannot be empty.\n");
                                break;
                            }
                            if (um < 0 || um > 100) {
                                System.out.println("Invalid marks.\n");
                                break;
                            }
                            Student us = new Student(ur, un, ue, uc, um);
                            sm.updateStudent(us);
                        } catch (NumberFormatException nfe) {
                            System.out.println("Invalid number format.\n");
                        } catch (StudentNotFoundException snfe) {
                            System.out.println(snfe.getMessage() + "\n");
                        }
                        break;
                    }
                    case "4": {
                        try {
                            System.out.print("Enter Roll No to search: ");
                            Integer sr = Integer.valueOf(sc.nextLine().trim());
                            Student s = sm.searchStudent(sr);
                            s.display();
                        } catch (NumberFormatException nfe) {
                            System.out.println("Invalid number format.\n");
                        } catch (StudentNotFoundException snfe) {
                            System.out.println(snfe.getMessage() + "\n");
                        }
                        break;
                    }
                    case "5":
                        sm.viewAllStudents();
                        break;
                    case "6":
                        System.out.println("Program execution completed.");
                        return;
                    default:
                        System.out.println("Invalid option.\n");
                }
            } catch (InterruptedException ie) {
                System.out.println("Operation interrupted.\n");
            } catch (Exception e) {
                System.out.println("Unexpected error: " + e.getMessage() + "\n");
            }
        }
    }
}
