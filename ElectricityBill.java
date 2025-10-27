
package org.ictkerala.assignment;

import java.util.Scanner;

/*To calculate the electricity bill based on the number of units consumed.
 * 1st 100 units-Rs.5 per unit, next 100 units-Rs.7 per unit, 
 * Above 200 units-Rs.10 per unit.
 * Rs.100 as fixed charge to the final bill
 */
public class ElectricityBill {
	
	public static void main(String[] args) {

		int unit;
		int bill;
		int unit_charged;
	
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the units consumed: ");
		unit=sc.nextInt();
		
		if(unit<=100) {
			unit_charged=unit*5;
		}
		else if(unit<=200) {
			unit_charged=(100*5)+((unit-100)*7);
		}
		else {
			unit_charged=(100*5)+(100*7)+((unit-200)*10);
		}
		
		bill=100+unit_charged;
		System.out.println("Electricity bill is: "+bill);
	}
}

//	public class ElectricityMain {
//
//		public static void main(String[] args) {
//			ElectricityBill e1=new ElectricityBill();
//			e1.getDetails();
//			e1.display();
//			ElectricityBill e2=new ElectricityBill();
//			e2.getDetails();
//			e2.display();
//			ElectricityBill e3=new ElectricityBill();
//			e3.getDetails();
//			e3.display();}


