package Day06_StringBuilder_StringBuffer;

public class StringBuilderReverse {
    public static void main(String[] args){
        StringBuilder sb=new StringBuilder("Hello, World!");
        sb.reverse();
        System.out.println("Reversed string: "+sb.toString());
    }
}
