public class IT25103034Lab1Q5 
{

  
    public static int add(int num1, int num2)
	{
        return num1 + num2;
    }

   
    public static int multiply(int num1, int num2) 
	{
        return num1 * num2;
    }

  
    public static int square(int num)
	{
        return num * num;
    }

    public static void main(String[] args) 
	{
       
        int result1 = square(add(multiply(3, 4), multiply(5, 7)));
        
        System.out.println("Expression 1 result: " + result1);
        int result2 = add(square(add(4, 7)), square(add(8, 3)));
        
        System.out.println("Expression 2 result: " + result2);
    }
}