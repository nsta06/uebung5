package h1;

import java.util.Arrays;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] myArray = {54,64,37,310};
		int j = myArray.length -1;
		
		for (int i = 0; i < myArray.length/2; i++, j--) {
			int temp = myArray[i];
			myArray[i] = myArray[j];
			myArray[j] = temp;
		}
		System.out.println(Arrays.toString(myArray));
	}

}
