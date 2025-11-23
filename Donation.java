package com.codegnan.inheritance;

import java.util.Scanner;

public class Donation {
	    private int donorId;
	    private int amount;

	    public void setDonorId(int donorId) {
	        this.donorId = donorId;
	    }

	    public void setAmount(int amount) {
	        this.amount = amount;
	    }

	    public int getDonorId() {
	        return donorId;
	    }

	    public int getAmount() {
	        return amount;
	    }
	}

	class CorporateDonation extends Donation {

	    // Method 1: amount2 × 4 (cap at 10000)
	    public int computeMatch1(int amount2) {
	        int result = amount2 * 4;
	        if (result > 10000) result = 10000;
	        return result;
	    }

	    // Method 2: fixed 40
	    public int computeMatch2(int x) {
	        return 40;
	    }

	    // Method 3: amount3 × 4 + 40 (cap at 10000)
	    public int computeMatch3(int amount3) {
	        int result = (amount3 * 4) + 40;
	        if (result > 10000) result = 10000;
	        return result;
	    }
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        int id = sc.nextInt();
	        int amount = sc.nextInt();
	        int amount2 = sc.nextInt();
	        int fixed = sc.nextInt(); // not required for calculation, method returns 40 always
	        int amount3 = sc.nextInt();

	        CorporateDonation cd = new CorporateDonation();
	        cd.setDonorId(id);
	        cd.setAmount(amount);

	        System.out.println(cd.computeMatch1(amount2));
	        System.out.println(cd.computeMatch2(fixed));
	        System.out.println(cd.computeMatch3(amount3));
	        System.out.println(cd.getDonorId());
	        System.out.println(cd.getAmount());
	        sc.close();
	        }
	}



