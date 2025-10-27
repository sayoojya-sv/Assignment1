
package org.ictkerala.assignment;

import java.util.Scanner;

/*To calculate the final price after discount.
 * amount>5000-20% discount, amount>2000-10% discount, otherwise no discount
 */
public class SimpleDiscount {
	public static void main(String[] args) {
	double amount;
	double bill;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the amount: ");
		amount=sc.nextDouble();
		if(amount>=5000) {
			bill=amount-(amount*0.20);
		}
		else if(amount>=2000) {
			bill=amount-(amount*0.10);
		}
		else {
			bill=amount;
		}
		System.out.println("Final price:"+ String.format("%.2f", bill));
	}
	
}
