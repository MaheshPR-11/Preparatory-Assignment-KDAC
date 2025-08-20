package com.Assignment_Q1;

public class Question1 {
 public static void main(String[] args) {
	 int [] num = new int[args.length];
	for(int i =0; i< args.length; i++) {
		num[i] = Integer.parseInt(args[i]);
	}
	
	int greater = 0;
	
	System.out.print("Entered Numbers Are : " );
	for(int i=0; i<num.length; i++) {
		System.out.print(num[i]+ " ");
		if(greater < num[i]) {
			greater = num[i];
		}
	}
	System.out.println(" ");
	System.out.print("Greatest Number is :");
	System.out.println(greater);
}
}
