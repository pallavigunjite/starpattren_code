package com.star_pattran;

public class dimndpattran {


	public static void main(String[] args) {
		for(int line =0;line<=5;line++) {
			for(int stars=5;stars>=line;stars--) {
				System.out.print(" ");
			}
			for(int k=0;k<=line;k++) {
				System.out.print("* ");
			}
			System.out.println();
			
		}//lower part
		for(int line=0;line<=5;line++) {
			for(int space =0;space<=line+1;space++) {
				System.out.print(" ");
			}
			for(int stars=5;stars>=line+1;stars--) {
				System.out.print("* ");
			}
			System.out.println();
		}

	}

}

	