public class Calculator {
 
public int add(int a, int b) { 
return a + b; 
} 
public int multiply(int a, int b) { 
return a * b; 
} 
public int square(int a) { 
return a * a; 
} 
} 
public class Lab1Q5{
     public static void main(String[] args){
	 
	 Calculator cal =  new Calculator();
	 
	 int  a = cal.multiply(3,4);
	 int  b = cal.multiply(5,7);
     int  c = cal.add(a,b);
     int  result01 = cal.square(c);
	 
	 System.out.println("(3*4+5*7)^2 = "+result01);
	 
	  int  d = cal.add(4,7);
	  int  e = cal.add(8,3);
	  int  f= cal.square(d);
	  int  g = cal.square(e);
	  int  result02 = cal.add(f,g);
		
	 System.out.println("(4+7)^2 +(8+3)^2 = "+result02);
		}
}