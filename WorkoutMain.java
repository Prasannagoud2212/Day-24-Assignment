package com.codegnan.inheritance;

import java.util.Scanner;

public class WorkoutMain {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int id = sc.nextInt();
	        int calories = sc.nextInt();
	        int calories2 = sc.nextInt();
	        int x = sc.nextInt();
	        int calories3 = sc.nextInt();

	        CardioWorkout cw = new CardioWorkout();

	        cw.setMemberId(id);
	        cw.setCalories(calories);

	        int r1 = cw.computeCalories1(calories2);
	        int r2 = cw.computeCalories2(x);
	        int r3 = cw.computeCalories3(calories3);

	        System.out.println(r1);
	        System.out.println(r2);
	        System.out.println(r3);
	        System.out.println(cw.getMemberId());
	        System.out.println(cw.getCalories());

	        sc.close();
	    }
	}



