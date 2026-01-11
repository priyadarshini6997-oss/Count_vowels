package com.index;

import java.util.Scanner;

public class Test_Ass6_pro3 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the characters: ");
		String words = sc.nextLine();
		
		int count=0;
		
		for(int i=0;i<words.length();i++) {
		char alp = words.charAt(i);
		if(alp=='a'||alp=='e'||alp=='i'||alp=='o'||alp=='u') {
			count++;
		}
		}
		System.out.println("The number of VOWELS : "+count);
		sc.close();
		
		

	}

}
