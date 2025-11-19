package h2;

import java.util.Arrays;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n= 299;
		int digits= 0;
		int[]a= new int[9];
		int currentIndex = a.length - 1;
	    int tempN = n;
		 
		if (n == 0) {
		digits = 1;
		} else {
		    int tempN1 = n; 
		while(tempN1>0) {
		int digit = tempN1 % 10;
		a[currentIndex] = digit;
		tempN1 = tempN1 / 10;
		currentIndex--;
        digits++;
		}
		System.out.println("Anzahl der Ziffern: " + digits);
		System.out.println("Array a: " + Arrays.toString(a));
		}
	}

}
