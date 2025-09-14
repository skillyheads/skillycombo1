package com.skillyheads.j3basics;

import java.util.Scanner;

public class OOPSStudentMarks {
    public static void main(String[] args) {
        //input
        Student[] students = new Student[2];

        Scanner sc = new Scanner(System.in);
        for (int s = 0; s < 2; s++) {
            Student std = new Student();
            System.out.println("Enter student " + (s + 1) + " name");
            std.name = sc.nextLine();
            System.out.println("Enter student " + (s + 1) + " rollnumber");
            std.rollNumber = sc.nextLine();
            for (int i = 0; i < 6; i++) {
                System.out.println("Enter subject " + (i + 1) + " m of student " + (s + 1));
                std.marks[i] = Integer.parseInt(sc.nextLine());
            }
            students[s] = std;
        }

        // business logic
        int max_total = 600;
        int aquired_marks = 0;
        for (Student std : students) {
            for (int i = 0; i < 6; i++) {
                aquired_marks += std.marks[i];
            }

            double percentage = ((aquired_marks / 600.0) * 100);
            aquired_marks = 0;
            //output logic
            System.out.println("Total percentage of student " + std.name + " is " + percentage);
        }
    }
}
