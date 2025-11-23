package com.codegnan.inheritance;

	public class CardioWorkout extends Workout {

	    // Method 1: calories × 1.5
	    public int computeCalories1(int calories2) {
	        int result = (int) Math.floor(calories2 * 1.5);
	        return Math.min(result, 1000);
	    }

	    // Method 2: fixed 30 calories
	    public int computeCalories2(int x) {
	        return 30;
	    }

	    // Method 3: calories × 1.5 + 30
	    public int computeCalories3(int calories3) {
	        int result = (int) Math.floor(calories3 * 1.5 + 30);
	        return Math.min(result, 1000);
	    }
	}



