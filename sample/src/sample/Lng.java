import java.util.Arrays;

public class ArrayDemopo {
	public static void main(String[] args) {
		int[] arr1= {10,24,30,40};
		int position =2;
		int value =25;
		int[] newArr1 = new int[arr1.length +1];
		for(int i =0; i<position;i++) {
			newArr1[i]=arr1[i];
		}
		newArr1[position] =value;
		for (int i = position ;i<arr1.length;i++) {{
			newArr1[i+1]=arr1[i];
		}
		System.out.println("1.Insert :" + Arrays.toString(newArr1));
		
		
		// LEFT ROTATION
		int [] arr3= {10,20,30,40};
		int first =arr3[0];
		for(int i=0;i<arr3.length -1;i++) {
			arr3[i]=arr3[i+1];
		}
		arr3[arr3.length -1] =first;
		System.out.println("2.Left Rotation :" + Arrays.toString(arr3));
		
		// RIGHT ROTATION
	