package com.rc.Numbers;
import java.util.Scanner;
//wajp to print the number between 1 to n in reverse order
public class Program1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int n=sc.nextInt();
		for(int i=n;i>0;i--)
		{
			System.out.println(i);
		}
		
	}

}
