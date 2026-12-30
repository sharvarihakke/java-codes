public class MemorySize{
		public static void main(String[] args)
{
int Val=Integer.SIZE;
System.out.println((Val/8)+"byte" );
System.out.println((Val)+"bit" );

Val=Float.SIZE;
System.out.println((Val/8)+"byte" );
System.out.println((Val)+"bit" );

Val=Character.SIZE;
System.out.println((Val/8)+"byte");
System.out.println((Val)+"bit" );

Val=Byte.SIZE;
System.out.println("Boolean =" + (Val/8) + "byte" );
System.out.println("Boolean =" + (Val) + "bit" );
}
}