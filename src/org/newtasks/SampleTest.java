package org.newtasks;

public class SampleTest {

	public static void main(String[] args) {
		
	int[] a= {1,2,6,7,4,9,3,0,5,8};
		
	for (int i = 0; i < a.length; i++) {

		for (int j = i+1; j < a.length; j++) {
			
			if (a[i]>a[j]) {
				
				int n=a[i];
				
				a[i]=a[j];
				
				a[j]=n;
				
			}
		}
	}
		
	for (int i = 0; i < a.length; i++) {
		System.out.print(a[i]);
	}
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
