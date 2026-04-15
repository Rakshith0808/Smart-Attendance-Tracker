/*
Project: Smart Attendance Tracker

Description:
A Java application to manage student attendance. 
It calculates attendance percentage, assigns grades, identifies defaulters, 
and highlights top-performing students.

Features:
- Add student details (ID, Name, Total Classes, Attended Classes)
- Calculate attendance percentage
- Classify status (Excellent / Safe / Detained Risk)
- Assign grades (A / B / C)
- Search student by ID
- View all student records
- Show defaulters (attendance < 75%)
- Find top performer (highest attendance)
- Input validation for incorrect data
*/
import java.util.*;

class Student {
    int id;
    String name;
    int total;
    int attended;

    Student(int id, String name, int total, int attended) {
        this.id = id;
        this.name = name;
        this.total = total;
        this.attended = attended;
    }

    double getPercentage() {
        return (attended * 100.0) / total;
    }

    String getStatus() {
        double p = getPercentage();
        if (p >= 90) return "Excellent";
        else if (p >= 75) return "Safe";
        else return "Detained Risk";
    }

    String getGrade() {
        double p = getPercentage();
        if (p >= 90) return "A";
        else if (p >= 75) return "B";
        else return "C";
    }
}

public class Smart_Attendance_Tracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();

        while (true) {
            System.out.println("1.Add Student");
            System.out.println("2.View All Students");
            System.out.println("3.Search Student by ID");
            System.out.println("4.Show Defaulters");
            System.out.println("5.Top Performer");
            System.out.println("6.Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Total Classes: ");
                int total = sc.nextInt();

                System.out.print("Attended Classes: ");
                int attended = sc.nextInt();

                if (attended > total || total <= 0 || attended < 0) {
                    System.out.println("Invalid input");
                    continue;
                }

                list.add(new Student(id, name, total, attended));

            } else if (choice == 2) {
                for (Student s : list) {
                    double p = s.getPercentage();
                    System.out.println("ID: " + s.id + " | Name: " + s.name + " | Attendance: " + p + "% | Grade: " + s.getGrade() + " | Status: " + s.getStatus());
                }

            } else if (choice == 3) {
                System.out.print("Enter ID to search: ");
                int searchId = sc.nextInt();
                boolean found = false;

                for (Student s : list) {
                    if (s.id == searchId) {
                        double p = s.getPercentage();
                        System.out.println("ID: " + s.id + " | Name: " + s.name + " | Attendance: " + p + "% | Grade: " + s.getGrade() + " | Status: " + s.getStatus());
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Student not found");
                }

            } else if (choice == 4) {
                for (Student s : list) {
                    if (s.getPercentage() < 75) {
                        double p = s.getPercentage();
                        System.out.println("ID: " + s.id + " | Name: " + s.name + " | Attendance: " + p + "% | Status: Defaulter");
                    }
                }

            } else if (choice == 5) {
                if (list.size() == 0) {
                    System.out.println("No students available");
                    continue;
                }

                Student top = list.get(0);

                for (Student s : list) {
                    if (s.getPercentage() > top.getPercentage()) {
                        top = s;
                    }
                }

                double p = top.getPercentage();
                System.out.println("Top Performer -> ID: " + top.id + " | Name: " + top.name + " | Attendance: " + p + "%");

            } else {
                break;
            }
        }
        sc.close();
    }
}