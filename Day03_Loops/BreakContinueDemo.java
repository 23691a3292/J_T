package Day03_Loops;

public class BreakContinueDemo {
    public static void main(String[] args){
        for(int i=1;i<=10;i++){
            if(i==5){
                break; // exit the loop
            }
            System.out.println(i);
        }
        System.out.println("Loop exited");
        
        for(int i=1;i<=10;i++){
            if(i==5){
                continue; // skip the current iteration
            }
            System.out.println(i);
        }
        System.out.println("Loop completed");
    }
    
}
