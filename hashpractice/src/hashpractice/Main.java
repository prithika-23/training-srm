package hashpractice;

import java.util.HashSet;

public class Main {

	public static void main(String[] args) {
		HashSet<Integer> b=new HashSet<>();
		b.add(5);
		b.add(15);
		b.add(10);
		HashSet<Integer> a=new HashSet<>();
		a.add(10);
		a.add(20);
		a.add(30);
		a.add(40);
		a.add(50);
		System.out.println(a.addAll(b));
		System.out.println(a);
		// TODO Auto-generated method stub

	}

}
