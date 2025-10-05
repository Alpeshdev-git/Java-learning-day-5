package Arrangeaplha;

import java.util.Set;
import java.util.TreeSet;

public class Arrange {

	public static void main(String[] args) {
		Set<String> s=new TreeSet<>(new Comp());
		s.add("ALpesh");
		s.add("Allpesh");
		s.add("Aarshal");
		s.add("henry");
		s.add("raj");
		s.add("Chhaya");
		
		for(String s1:s)
		{
			System.out.println(s1);
		}
		

	}

}
