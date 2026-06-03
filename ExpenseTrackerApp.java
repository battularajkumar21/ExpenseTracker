package com.expensetracker.main;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.expensetracker.service.ExpenseService;

public class ExpenseTrackerApp {
	
	private static Scanner Sc = new Scanner(System.in);
	private static ExpenseService es = new ExpenseService();
	
	private static String readStringInput()
	{
		return Sc.nextLine();
	}
	
	private static double readDoubleInput()
	{
		double d1 = 0.0;
		try
		{
			d1 = Sc.nextDouble();
			Sc.nextLine(); 
		}
		catch(InputMismatchException e)
		{
			System.out.println(e.getMessage());
		}
		return d1;
	}
	
	public static void main(String[] args) {
		
		while(true)
		{
			showMenu();
			int choice = Sc.nextInt();
			Sc.nextLine(); 
			
			if(choice == 5)
			{
				System.out.println("Exiting application...");
				break;
			}
			
			handleUserChoice(choice);
			System.out.println("----------------------------------");
		}
	}
	
    public static void showMenu()
    {
    	System.out.println("Expense Tracker Menu:\r\n"
    			+ "1. Add Expense\r\n"
    			+ "2. View All Expenses\r\n"
    			+ "3. View Expenses by Category\r\n"
    			+ "4. Calculate Total Expenses\r\n"
    			+ "5. Exit\r\n");
    }
    
    public static void handleUserChoice(int choice)
    {
    	switch(choice)
    	{
    	  case 1:
    	   {
    		   System.out.print("Enter description: \n");
    		   String d = readStringInput();

    		   System.out.print("Enter amount: \n");
    		   double a = readDoubleInput();

    		   System.out.print("Enter category: \n");
    		   String c = readStringInput();

    		   es.addExpense(d, a, c);
    		   System.out.println("Expense added successfully");
    		   break;
    	   }
    	   
    	 case 2:
   	      {
   		       es.viewAllExpenses();
   		       break;
   	      }
    	   
    	 case 3:
    	  {
    		   System.out.print("Enter category: ");
    		   String category = readStringInput();
    		   es.viewExpensesByCategory(category);
    		   break;
    	  }
    	   
    	 case 4:
    	 {
    		 System.out.println("Total expenses: "+es.calculateTotalExpenses());
    		 break;
    	 }
    	   
    	 default:
    	 {
    		 System.out.println("Invalid choice. Try again.");
    	 }
    	}
    }
}