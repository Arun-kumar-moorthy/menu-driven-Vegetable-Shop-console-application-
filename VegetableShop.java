package vegetable_Shop;

import java.io.*;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

class Vegetable{
	int id;
	String name;
	int price;
	int quantity;
	
	public Vegetable(int id , String name , int price , int quantity){
		this.id=id;
		this.name=name;
		this.price=price;
		this.quantity=quantity;
	}
	
	public void display(){
		System.out.println(id+"."+name+" Rs:"+price+" Qty:"+quantity);
	}

}

public class VegetableShop {

	static Scanner sc=new Scanner(System.in);
	
	static ArrayList<Vegetable> Vlist=new ArrayList<>();
	
public static void savebilltofile(String content) {
	try {	
	FileWriter F=new FileWriter("Bill.txt" ,true);
	F.write(content);
	F.write("________________________");
	F.close();
	System.out.println("The Bill is saved Sucessfully");
	}
	catch(Exception e) {
		System.out.println("ERROR IN The Saving Bill!!");
		
	}
		
	}
	public static void main(String[] args) {
	
		int select;
	

	while(true) {
		System.out.println("---MSD Vegetables Shop Menu---");
		System.out.println("NO-1 -> Add Vegetables");
		System.out.println("NO-2 ->View All Vegetables");
		System.out.println("NO-3 -> Buy Vegetables");
		System.out.println("NO-4 -> Today Offers ");
		System.out.println("NO-5 ->Exit");
		
		System.out.println("\nSelect your Option :");
		try{
			select=sc.nextInt();
		
		if(select==1) {
			Addvegetables();
			
		}
		else if (select==2) {
			Viewallvegetables();
		}
		else if(select==3) {
			buyvegetables();
		}
		else if(select==4) {
			System.out.println("Today Offer : Buy 2kg Get 1Kg Free!");
		}
		 else if(select==5) {
			 System.out.println("Thank You !! Wellcome 😊");
			 break;
		 }
		 else {
			 System.out.println("Invalid Selection !!! try again ->");
		 }
		
		}
		catch(Exception e) {
			System.out.println("please enter Numbers only !!!\n");
			sc.nextLine();
			continue;
		}
	
	}
	}

	 static void Addvegetables() {
	 try {
		 
	 
		System.out.print("Enter ID :");
		int id=sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter the Name :");
		String name=sc.nextLine();
		
		System.out.print("Enter Price :");
		int price=sc.nextInt();
		
		System.out.print("Enter the Quantity :");
		int qty=sc.nextInt();
		
		if(price<=0 || qty<=0) {
			System.out.println("The Price and Quantity must be a Positive values");
			return;
		}
		
		Vegetable view=new Vegetable(id ,name ,price , qty);
		
		Vlist.add(view);
		
		System.out.println("\nThe vegetables are Filled Sucessfully ");
	}
	 
	 catch(Exception e) {
		 System.out.println("Invalid Input !! Please Enter valid Values");
		 sc.nextLine();
	 }
	 }

	 static void buyvegetables() {
		 try {
		if (Vlist.isEmpty()) {
			System.out.println("Vegetables Are 'OUT OF STOCK'!!");
			return;
		}
		
		System.out.println("Buy A Vegetables using Id");
		int buyID=sc.nextInt();
		
		Vegetable selectedveg=null;
		
		for(Vegetable v: Vlist) {
			if(v.id==buyID) {
				selectedveg=v;
				break;
			}
			
		}
		if (selectedveg==null) {
			System.out.println("Vegetables not Selected!");
			return;
		}
		
		System.out.println("Enter Need of Quantity:");
	int eqty=sc.nextInt();
	
	if(eqty<=0) {
		System.out.println("Invalid Quantity");
		return;
	}
	if(eqty>selectedveg.quantity) {
		System.out.println("out of Stock!");
		return;
	}
	
	int Total=eqty*selectedveg.price;
	selectedveg.quantity -= eqty;
	
	
	System.out.println("Vegetable purchased successfully");
	System.out.println("Vegetables Name:"+selectedveg.name);
	System.out.println("No Of Quantity:"+eqty);
	System.out.println("Total Bill Amount:"+Total);
	String bill = 
		    "Vegetable: " + selectedveg.name + "\n" +
		    "Price: " + selectedveg.price + "\n" +
		    "Quantity: " + eqty + "\n" +
		    "Total Amount: ₹" + Total;

	savebilltofile(bill);
	
	System.out.println("\nTHANK YOU ~");
		
	}
	 catch(Exception e) {
		 System.out.println("Please Enter valid values");
		 sc.nextLine();
	 }
		 
	 }
	 

	
	public static void Viewallvegetables() {
		if(Vlist.isEmpty()) {
			System.out.println("Vegetables are not Avaliable!!");
		}
		System.out.println("\nID  NAME  PRICE  QUANTITY");
		for(Vegetable V : Vlist) {
			V.display();
		}
		
	}
	
}
