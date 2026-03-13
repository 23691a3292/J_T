package Day10_ExceptionHandling;

public class TryCatchDemo {
    public static void main(String[] args){
        try{
            int a=10;
            int b=0;
            int c=a/b; // This will throw ArithmeticException
            System.out.println("Result: "+c);
        }catch(ArithmeticException e){
            System.out.println("Cannot divide by zero. Please provide a non-zero divisor.");
        }
    }
}
