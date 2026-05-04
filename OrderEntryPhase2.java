package orderEntryPhase2;

import java.util.Scanner;

public class OrderEntryPhase2 {
	    public static void main(String[] args) {
	    	        // Nathan Talbot CIS406 Order Entry Phase 2
	    	
	    	        Scanner input = new Scanner(System.in);
	    	        		
	    	        		        System.out.print("Enter Item Number: ");;
	    	        		                String itemNumber = input.nextLine();
	    	        		                
	    	        		        System.out.print("Enter Item Description: ");;
	    	        		                String itemDescription = input.nextLine();
	    	        		                                
	    	        		        System.out.print("Enter Item Price: ");;
	    	        		        double itemPrice = input.nextDouble();
	    	        		                                                
	    	        		        System.out.print("Enter Quantity Ordered: ");;
	    	        		        int quantity = input.nextInt();
	    	        		                                                                
	    	        		        System.out.print("Enter Tax Percentage: ");;
	    	        		        double taxPercent = input.nextDouble();
	    	        		                                                                                
	    	        		        System.out.print("Enter Discount Percentage: ");;
	    	        		        double discountPercent = input.nextDouble();
	    	        		                                                                                                
	    	        		        double grossAmount = itemPrice * quantity;
	    	        		        double taxAmount = grossAmount * (taxPercent / 100);
	    	        		        double discountAmount = grossAmount * (discountPercent / 100);
	    	        		        double netAmount = (grossAmount + taxAmount) - discountAmount;
	    	        		                                                                                                                                
	    	        		        System.out.println("\nItem#\tDesc\t\tPrice\tQty\tGross\tTax%\tTax$\tDisc%\tDisc$\tNet");
	    	        		        System.out.printf("%s\t%s\t%.2f\t%d\t%.2f\t%.2f\t%.2f\t%.2f\t%.2f\t%.2f%n", 
	    	        		        itemNumber, itemDescription, itemPrice, quantity, grossAmount, 
	    	        		        taxPercent, taxAmount, discountPercent, discountAmount, netAmount);
	    	        		                                                                                                                                                            
	    	        		        input.close();
	    }
}