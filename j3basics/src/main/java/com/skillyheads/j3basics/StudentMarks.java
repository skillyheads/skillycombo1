package com.skillyheads.j3basics;

import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {
        //input
        String name;
        String rollNumber;
        int[] marks = new int[6];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter student name");
        name = sc.nextLine();
        System.out.println("Enter student rollnumber");
        rollNumber = sc.nextLine();
        for (int i=0;i<6;i++) {
            System.out.println("Enter subject " + (i+1)+ " marks");
            marks[i] = Integer.parseInt(sc.nextLine());
        }

        // business logic
        int max_total = 600;
        int aquired_marks = 0;
        for(int i=0;i<6;i++){
            aquired_marks += marks[i];
        }
        double percentage = (aquired_marks*100)/600;

        //output logic
        System.out.println("Total percentage:"+ percentage);
    }
}
