package Arrangeaplha;

import java.util.Comparator;

public class Comp implements Comparator<String>{

	public Comp() {
		
	}
         
	public int compare(String s1,String s2)
	{
		int diff=0;
		if(s1.length()-s2.length()>0)
		{
			return 1;
		}
		else if(s1.length()-s2.length()<0)
		{
			return -1;
		}
		else
		{
			diff=s1.compareTo(s2);
		}
		return diff;
	}
	    
}
