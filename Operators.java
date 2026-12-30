public class Operators{
		public static void main(String[] args)
{
System.out.println(" ****Arithmetic operators ****");
int a = 10;
int b = 20;
int c = a+b;
System.out.println("Addition = " + c);
int s = a-b;
System.out.println("Substraction = " + s);
int m = a*b;
System.out.println("Multiplication = " + m);
int d = b/a;
System.out.println("Division = " + d);
int mod = a%b;
System.out.println("Modulus = " + mod);
System.out.println(" ****Relational operators ****");
System.out.println("Equal to = " + (a==b));
System.out.println("Not equal to = " + (a!=b));
System.out.println("Grater than = " + (a>b));
System.out.println("Less than = " + (a<b));
System.out.println("Greater than or Equal to = " + (a>=b));
System.out.println("Less than or Equal to = " + (a<=b));
System.out.println(" ****Logical operators ****");
System.out.println("Logical AND = " + (a>b && a<b));
System.out.println("Logical OR = " + (a>b || a<b));
System.out.println("Logical NOT = " + (!(a<b)));
System.out.println(" ****Increment and Decrement operators ****");
System.out.println("\n **** Poat Increment and Decrement ****");
a++;
System.out.println("Increment = " + a );
b++;
System.out.println("Increment = " + b );
a--;
System.out.println("Decrement = " + a );
b--;
System.out.println("Decrement = " + b );
System.out.println("\n **** Pree Increment and Decrement ****");
++a;
System.out.println("Increment = " + a );
++b;
System.out.println("Increment = " + b );
--a;
System.out.println("Decrement = " + a );
--b;
System.out.println("Decrement = " + b );
}
}