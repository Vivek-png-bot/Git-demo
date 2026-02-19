package Com.coding;

import java.util.Scanner;

public class ScannerClass {

	public static void main(String[] args) {
		
		Scanner S = new Scanner(System.in);
		System.out.println("Enter age");
		//S.nextInt();
		
		int Num = S.nextInt();
		System.out.println("My age is " + Num);

	}

}
