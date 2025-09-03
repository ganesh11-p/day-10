package com.codegnan.SwitchCase;

import java.util.Scanner;

public class CanteenMenu {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int teaPrice = 10, coffeePrice = 15, samosaPrice = 20;
		int teaQuantity = 0, coffieQuantity = 0, samosaQuantity = 0;
		int choice;
		double taxRate = 0.05;
		do {
			System.out.println("============CANTEEN MENU=================");
			System.out.println("============1. View Menu=================");
			System.out.println("============2. Order Items===============");
			System.out.println("============3. View Bill=================");
			System.out.println("============4. Checkout and Exit=========");
			System.out.println("Enter Your Choice");
			choice = sc.nextInt();
			switch (choice) {
			case 1:
				System.out.println("----Menu----");
				System.out.println("1.Tea     -$" + teaPrice);
				System.out.println("2.Coffee  -$" + coffeePrice);
				System.out.println("3.Samosa  -$" + samosaPrice);
				break;
			case 2:
				System.out.println("Enter a item number from menu to order");
				int item = sc.nextInt();
				System.out.println("Enter quantity");
				int qty = sc.nextInt();
				if (qty <= 0) {
					System.out.println("Quantity must be greater than zero");
					break;
				}
				
				switch (item) {
				case 1:
					teaQuantity += qty;
					System.out.println(qty + " Tea(s) Added");
					break;
				case 2:
					coffieQuantity += qty;
					System.out.println(qty + " Coffie(s) Added");
					break;
				case 3:
					samosaQuantity += qty;
					System.out.println(qty + " Samosa(s) Added");
					break;
				default:
					System.out.println("Invalid item number please choose from (1-3)");
					break;
				}
				break;
			case 3:
				int  teaTotal = teaQuantity*teaPrice;
				int  coffieTotal = coffieQuantity*coffeePrice;
				int  samosaTotal = samosaQuantity*samosaPrice;
				double subTotal = teaTotal + coffieTotal + samosaTotal;
				double tax = subTotal * taxRate;
				double grandTotal = subTotal + tax;
				System.out.println("Your Total Bill is :");
				System.out.println("");
				if (teaQuantity>0) {
					System.out.println("Tea       X     "+coffieQuantity +"  =  "+"  $"+coffieTotal);
				}
				if(coffieQuantity>0) {
					System.out.println("Coffiee   X     "+coffieQuantity +"  =  "+"  $"+coffieTotal);
				}
				if(samosaTotal>0) {
					System.out.println("Samosa    X     "+samosaQuantity    +"  =  "+"  $"+samosaTotal);
				}
				if(subTotal==0) {
					System.out.println("No Item ordered yet...");
				}else {
					System.out.println("----------------------------------------------------------");
					System.out.println("Sub Total          =    "+"$"+subTotal );
					System.out.println("Tax                =    "+"$"+tax);
					System.out.println("Total              =    "+"$"+tax);
					System.out.println("----------------------------------------------------------");
				}
				break;
			case 4:
				System.out.println("Thank you!............");
				break;
			default:
				System.out.println("Please enter a valid choice");
				break;

			}
		} while (choice != 4);

	}

}
