package com.skillyheads.j3basics;

import java.util.Scanner;

public class MultiStudentMarks {
    public static void main(String[] args) {
        //input
        String[] n = new String[5];
        String[] r = new String[5];
        int[][] m = new int[5][6];

        Scanner sc = new Scanner(System.in);
        for(int s =0 ;s<2;s++) {
            System.out.println("Enter student "+ (s+1)+ " name");
            n[s] = sc.nextLine();
            System.out.println("Enter student "+ (s+1)+ " rollnumber");
            r[s] = sc.nextLine();
            for (int i = 0; i < 6; i++) {
                System.out.println("Enter subject " + (i + 1) + " m of student "+(s+1));
                m[s][i] = Integer.parseInt(sc.nextLine());
            }
        }

        // business logic
        int max_total = 600;
        int aquired_marks = 0;
        for(int s=0;s<2;s++) {
            for (int i = 0; i < 6; i++) {
                aquired_marks += m[s][i];
            }

            double percentage = ((aquired_marks /600.0) * 100);
            aquired_marks = 0;
            //output logic
            System.out.println("Total percentage of student " +(s+1)+" is "+ percentage);
        }
    }
}
