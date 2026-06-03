package com.expensetracker.service;

import com.expensetracker.model.Expense;

public class ExpenseService {
  private Expense expense[]=new Expense[100];
  private int count=0;
  
  public void addExpense(String description, double amount, String category)
  {
	  if (count >= expense.length) {
          System.out.println("Expense limit reached!");
          return;
      }

      expense[count] = new Expense(description, amount, category);
      count++;
  }
  
  public void viewAllExpenses()
  {
	  System.out.println("All Expenses:");
	  for(int i=0;i<count;i++)
	  {
		  System.out.println(expense[i].getDescription()+" - "+expense[i].getAmount()+" ("+expense[i].getCategory()+")");
	  }
	  
  }
  
  public void viewExpensesByCategory(String category)
  {
	  boolean found=false;
	  System.out.println("Expenses in category '"+category+"' :");
	  for(int i=0;i<count;i++)
	  {
		  if(expense[i].getCategory().equalsIgnoreCase(category))
		  {
			  if(!found)
			  {
				  System.out.println(expense[i].getDescription()+" - "+expense[i].getAmount()+" ("+expense[i].getCategory()+")");
			  }
		  }
	  }
  }
  
  public double calculateTotalExpenses()
  {
	  double sum=0;
	  for(int i=0;i<count;i++)
	  {
		sum+=expense[i].getAmount();  
	  }
	  return sum;
  }
  
  public int getCount()
  {
	  return count;
  }
  
}
