//ARRAY TOSTRING
//package arraysdemo;
//import java.util.Arrays;
//
//class Main {
//    public static void main(String[] args) {
//        int[] a = {10, 20, 30};
//        System.out.println(Arrays.toString(a));
//    }
//}


//ARRAYS LENGTH
//package arraysdemo;
//import java.util.Arrays;
//
//class Main {
//    public static void main(String[] args) {
//        int[] a = {10, 20, 30, 40};
//        System.out.println(a.length);
//    }
//}

//ARRAY SORT
//package arraysdemo;
//import java.util.Arrays;
//class Main {
//    public static void main(String[] args) {
//        int[] a = {40, 10, 30, 20};
//        Arrays.sort(a);
//        System.out.println(Arrays.toString(a));
//    }
//}


//ARRAY SORT RANGE
//package arraysdemo;
//import java.util.Arrays;
//class Main {
//    public static void main(String[] args) {
//        int[] a = {50, 30, 10, 20, 40};
//        Arrays.sort(a, 1, 4);
//        System.out.println(Arrays.toString(a));
//    }
//}


//ARRAYS BINARYSEARH
//package arraysdemo;
//import java.util.Arrays;
//class Main {
//    public static void main(String[] args) {
//        int[] a = {10, 20, 30, 40, 50};
//        int index = Arrays.binarySearch(a, 30);
//        System.out.println(index);
//    }
//}

//ARRAY FILL
//package arraysdemo;
//import java.util.Arrays;
//class Main {
//    public static void main(String[] args) {
//        int[] a = new int[4];
//        Arrays.fill(a, 7);
//        System.out.println(Arrays.toString(a));
//    }
//}

//ARRAY FILL RANGE
//package arraysdemo;
//import java.util.Arrays;
//class Main {
//    public static void main(String[] args) {
//        int[] a = {10, 20, 30, 40, 50};
//        Arrays.fill(a, 1, 4, 0);
//        System.out.println(Arrays.toString(a));
//    }
//}

//ARRAY SETALL
//package arraysdemo;
//import java.util.Arrays;
//class Main {
//    public static void main(String[] args) {
//        int[] a = new int[5];
//        Arrays.setAll(a, i -> (i + 1) * 1);
//        System.out.println(Arrays.toString(a));
//    }
//}
//ARRAY CLONE
//package arraysdemo;
//import java.util.Arrays;
//class Main {
//    public static void main(String[] args) {
//        int[] a = {10, 20, 30};
//        int[] b = a.clone();
//        a[0] = 99;
//        System.out.println(Arrays.toString(a));
//        System.out.println(Arrays.toString(b));
//    }
//}


//ARRAY COPYOF
//package arraysdemo;
//import java.util.Arrays;
//class Main {
//    public static void main(String[] args) {
//        int[] a = {10, 20, 30};
//        int[] b = Arrays.copyOf(a, 5);
//        System.out.println(Arrays.toString(b));
//    }
//}


package arraysdemo;
import java.util.Arrays;
class Main {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50};
        int[] b = Arrays.copyOfRange(a, 1, 4);
        System.out.println(Arrays.toString(b));
    }
}
//MISMATCH
//package arraysdemo;
//import java.util.Arrays;
//public class Arraysexample{
//	public static void main(String[] args) {
//		int a[]= {10,20,50};
//		int b[]= {10,20,30};
//		
//		System.out.println(Arrays.mismatch(a,b));
//	}
//}

//DEEPTOSTRING
//package arraysdemo;
//import java.util.Arrays;
//public class Arraysexample{
//	public static void main(String[] args) {
//		int [][] a= {{1,2},{3,4}};	
//		System.out.println(Arrays.deepToString(a));
//	}
//}

//DEEPEQUALS
//package arraysdemo;
//import java.util.Arrays;
//public class Arraysexample{
//	public static void main(String[] args) {
//		int [][] a= {{1,2},{3,4}};
//		int [][] b= {{1,2},{3,4}};
//		System.out.println(Arrays.deepEquals(a,b));
//	}
//}

//STREAMSUM
//package arraysdemo;
//import java.util.Arrays;
//public class Arraysexample{
//	public static void main(String[] args) {
//		int [] a= {10,20,30,40};
//		int sum=Arrays.stream(a).sum();
//		System.out.println(sum);
//	}
//}


//STREAM MIN
//package arraysdemo;
//import java.util.Arrays;
//public class Arraysexample{
//	public static void main(String[] args) {
//		int [] a= {40,10,20,30};
//		int min=Arrays.stream(a).min().orElse(0);
//		System.out.println(min);
//	}
//}


//STREAM MAX
//package arraysdemo;
//import java.util.Arrays;
//public class Arraysexample{
//	public static void main(String[] args) {
//		int [] a= {40,10,20,30};
//		int max=Arrays.stream(a).max().orElse(0);
//		System.out.println(max);
//	}
//}


//STREAM AVERAGE
//package arraysdemo;
//import java.util.Arrays;
//public class Arraysexample{
//	public static void main(String[] args) {
//		int [] a= {40,10,20,30};
//		double avg=Arrays.stream(a).average().orElse(0);
//		System.out.println(avg);
//	}
//}


//STREAM FILTER
//package arraysdemo;
//import java.util.Arrays;
//public class Arraysexample{
//	public static void main(String[] args) {
//		int [] a= {1,2,3,4,5,6};
//		int [] even=Arrays.stream(a).filter( x->x%2 ==0).toArray();
//		System.out.println(Arrays.toString(even));
//	}
//}


//REVERS OF ARRAY
//package arraysdemo;
//import java.util.Arrays;
//public class Arraysexample{
//	public static void main(String[] args) {
//		int [] arr= {10,20,30,40,50};
//		int left=0;
//		int right=arr.length-1;
//		while (left<right) {
//			int temp = arr[left];
//			arr[left]=arr[right];
//			arr[right]=temp;
//			left++;
//			right--;
//	}
//		System.out.println(Arrays.toString(arr));
//}}



//REVERSE OF CHARACTER
//package arraysdemo;
//import java.util.Arrays;
//public class Arraysexample{
//	public static void main(String[] args) {
//		char [] s="hello".toCharArray();
//		int left=0;
//		int right=s.length-1;
//		while (left<right) {
//			char temp = s[left];
//			s[left++]=s[right];
//			s[right--]=temp;
//			}
//		System.out.println(new String(s));
//}}

//package arraysdemo;
//import java.util.Arrays;
//public class Arraysexample{
//	public static void main(String[] args) {
//		String word="malayalam";
//		char[] s=word.toCharArray();
//		int left=0;
//		int right=s.length-1;
//		boolean isPalindrome=true;
//		while (left<right) {
//			if(s[left]!=s[right]) {
//				isPalindrome=false;
//				break;
//			}
//			left++;
//			right--;
//			}
//		if(isPalindrome) {
//			System.out.println(word+" is palindrome");
//		}else {
//			System.out.println(word+" is not palindrome");
//		}
//		left=0;
//		right=s.length-1;
//		while(left<right) {
//		char temp = s[left];
//		s[left++]=s[right];
//		s[right--]=temp;
//		
//}}		
//}



//REMOVING DUPLICATES
//package arraysdemo;
//import java.util.Arrays;
//public class Arraysexample{
//	public static void main(String[] args) {
//		int[] arr= {1,1,2,2,3,4};
//		int j=0;
//		for(int i=0;i<arr.length;i++) {
//			if(j==0||arr[i]!=arr[j-1]) {
//				arr[j]=arr[i];
//				j++;
//			}
//		}
//		System.out.println("k="+j);
//		System.out.println(Arrays.toString(Arrays.copyOf(arr, j)));
//	}
//}

//ADD VALUE;
//package arraysdemo;
//import java.util.*;
//class Main{
//	public static void main(String[] args) {
//		ArrayList<Integer> a=new ArrayList<>();
//		a.add(10);
//	    a.add(20);
//	    System.out.println(a.add(30));
//	    System.out.println(a);
//	}
//}



//ARRAYS VALUE RANGE
//package arraysdemo;
//import java.util.*;
//class Main{
//	public static void main(String[] args) {
//		ArrayList<Integer> a=new ArrayList<>();
//		a.add(0,10);
//	    a.add(2,20);
//	    System.out.println(a.add(30));
//	    System.out.println(a);
//	}
//}


//package arraysdemo;
//import java.util.*;
//class Main{
//	public static void main(String[] args) {
//		ArrayList<Integer> a=new ArrayList<>();
//		a.add(10);
//	    a.add(20);
//	    System.out.println(a.add(30));
//	    System.out.println(a);
//	}
//}