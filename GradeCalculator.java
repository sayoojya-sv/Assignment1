package org.ictkerala.assignment;

import java.util.Scanner;

/*To find the average of marks and display the grade.
 * 90 and above-Grade A, 80-89-Grade B, 70-79-Grade C, 60-69-Grade D, Below 60-Grade F. 
 */
public class GradeCalculator {
	public static void main(String[] args) {

	int mark1;
	int mark2;
	int mark3;
	float avg;
	int grade;
	
//	void getDetails() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the marks: ");
		System.out.println("Enter first mark: ");
		mark1=sc.nextInt();
		System.out.println("Enter second mark: ");
		mark2=sc.nextInt();
		System.out.println("Enter third mark: ");
		mark3=sc.nextInt();
		avg=(mark1+mark2+mark3)/3;
		if(avg>=90) {
			System.out.println("Grade A");
		}
		else if(avg>=80) {
			System.out.println("Grade B");
		}
		else if(avg>=70) {
			System.out.println("Grade C");
		}
		else if(avg>=60) {
			System.out.println("Grade D");
		}
		else {
			System.out.println("Grade F");
		}
	}
	
	void display() {
		System.out.println();
	}
//	public static void main(String[] args) {
//		GradeCalculator m1=new GradeCalculator();
//		GradeCalculator m2=new GradeCalculator();
//		GradeCalculator m3=new GradeCalculator();
//		m1.getDetails();
//		m1.display();
//		m2.getDetails();
//		m2.display();
//		m3.getDetails();
//		m3.display();
//	}

}


