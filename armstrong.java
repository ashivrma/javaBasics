public class armstrong {
    public static void main(String[] args) {
        //int a= sc.nextInt();
        int num=153;
        int count=0;
        double sum=0;
        int temp=num;
        while(num>0){
            count++;
            temp=temp/10;
        }
        temp=num;
        while(temp>0){
            int digit=temp%10;
            sum=sum+Math.pow(digit,count);
            temp=temp/10;

        }
        if(sum==num){
            System.out.println("arm");

        }else{
            System.out.println("not arm");
        }

        
    }
}
