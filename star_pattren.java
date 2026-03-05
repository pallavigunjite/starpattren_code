package com.star_pattran;

public class star_pattren {

   public static void main(String[] args) {
		
	//1]########################################3
		
		for(int i=1;i<=5;i++) {
			
	         for(int j=1;j<=i;j++) {
	        	 
	         
				System.out.print(" *");
				
			}
			System.out.println("");
			
		}

    
		System.out.println("");
		
		
//]2]####################################

	
	for(int i=1;i<=5;i++) {
		
		for(int j=5;j>=i;j--) {
			
			System.out.print(" *");
			
		}
		System.out.println("");
	}
	System.out.println(" ");
	
	//3]#####################################
	
		for(int p=1;p<=5;p++) {
			
			for(int j=1;j<=p;j++) {
				System.out.print(" *");
				
			}
			
			System.out.println("");
		}
		
		for(int k=1;k<=4;k++) {
			
			for(int g=4;g>=k;g--){
				
				System.out.print(" *");
			}
			System.out.println(" ");
		}
		
		System.out.println(" ");
		
	//4]########################################
          for(int i=1;i<=4;i++) {
			
			for(int j=1;j<=i;j++) {
				
				System.out.print(" *");
			}
			
			System.out.println(" ");
			
			
		}
		
		System.out.println();
	
		//5]###################################
		
		for(int o=4;o>=1;o--) {
			for(int l=1;l<=o;l++) {
				System.out.print(" *");
			}
			System.out.println(" ");
			
		}
		
	System.out.println(" ");
	
	//6]#######################################
	
	for(int r=1;r<=5;r++) {
		for(int e=1;e<=5-r;e++) {
			System.out.print("");
		}
		for(int t=1;t<=2*r-1;t++) {
			System.out.print("*");
		}
		System.out.println(" ");
		
	}
	System.out.println(" ");
	
	
	
	//7#######################################
	
	for(int i =1;i<=5;i++) {
		
		for(int j=2;j>=5;j++) {
			System.out.print(" ");
		}
		for(int s=5;s>=i;s--) {
			
			System.out.print("* ");
		}
		System.out.println();
	}
	
}
	
}




















