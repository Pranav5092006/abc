import javax.management.RuntimeErrorException;

public class apptest {
    public static void main (String[] args){
        int a=15;
        int b=150;

        int sum=a+b;
        System.out.println("Testing Java Application");
        System.out.println("Value of A "+a);
        System.out.println("Value of B "+b);
        System.out.println("Calculated sum "+sum);

        if(sum==30){
            System.out.println("Test Passed");
        }
        else{
            throw new RuntimeException("Test Failed");
        }
    }
    
}
