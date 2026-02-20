
import java.util.Scanner;

/*public class training {
    public static void main(String[] args) {
        //humming weight problem
        int n=3;
        int count=0;
        while(n>0){ //>0 because the binary no should be greater than 0, only thrn it will  match the 
            if((n&1)==1){
                count++;
                n=n>>1;
            }
        }
        System.out.println(count);


    }
}
    */
public class training{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the value of n :");
        int n = sc.nextInt();
        int fact=1;
        for (int i=1; i<= n ; i++) {
            fact=fact*i;
            
        }
        System.out.println(fact);
    }
}
