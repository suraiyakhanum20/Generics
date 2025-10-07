package generic;

import java.util.List;

public class GenericInJava {
	public<T>void displayArrayElements(T[] elements){
		for(T ele:elements) {
			System.out.println("elements is"+ele);
		}
	}

	public static void main(String[] args) {
				// TODO Auto-generated method stub
GenericInJava obj=new GenericInJava();
Integer[] intarry= {10,20,30};
String[] strarr= {"hello","hai"};
obj.displayArrayElements(intarry);
obj.displayArrayElements(strarr);
		
		
	}

}
