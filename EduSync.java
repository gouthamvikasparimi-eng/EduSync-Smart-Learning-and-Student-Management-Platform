import java.util.ArrayList;
import java.util.Scanner;

// Student Class
class Student {
    private int id;
    private String name;
    private String course;
    private double marks;

    public Student(int id, String name, String course, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    public void displayStudent() {
        System.out.println("Student ID    : " + id);
        System.out.println("Student Name  : " + name);
        System.out.println("Course        : " + course);
        System.out.println("Marks         : " + marks);
        System.out.println("-----------------------------");
    }
}

// Teacher Class
class Teacher {
    private int teacherId;
    private String teacherName;
    private String subject;

    public Teacher(int teacherId, String teacherName, String subject) {
        this.teacherId = teacherId;
        this.teacherName = teacherName;
        this.subject = subject;
    }

    public void displayTeacher() {
        System.out.println("Teacher ID    : " + teacherId);
        System.out.println("Teacher Name  : " + teacherName);
        System.out.println("Subject       : " + subject);
        System.out.println("-----------------------------");
    }
}

// Course Class
class Course {
    private int courseId;
    private String courseName;

    public Course(int courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
    }

    public void displayCourse() {
        System.out.println("Course ID     : " + courseId);
        System.out.println("Course Name   : " + courseName);
        System.out.println("-----------------------------");
    }
}

// Main Class
public class EduSync {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {

            System.out.println("\n===== EduSync Platform =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. View Teacher");
            System.out.println("4. View Course");
            System.out.println("5. Exit");
            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Course Name: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Student Marks: ");
                    double marks = sc.nextDouble();

                    Student s = new Student(id, name, course, marks);

                    students.add(s);

                    System.out.println("Student Added Successfully");
                    break;

                case 2:

                    if (students.isEmpty()) {
                        System.out.println("No Students Available");
                    } else {

                        System.out.println("\n===== Student Details =====");

                        for (Student stu : students) {
                            stu.displayStudent();
                        }
                    }

                    break;

                case 3:

                    Teacher t = new Teacher(101, "Rahul Sharma", "Java Programming");

                    System.out.println("\n===== Teacher Details =====");

                    t.displayTeacher();

                    break;

                case 4:

                    Course c = new Course(201, "Full Stack Web Development");

                    System.out.println("\n===== Course Details =====");

                    c.displayCourse();

                    break;

                case 5:

                    System.out.println("Exiting EduSync Platform...");
                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (choice != 5);

        sc.close();
    }
}