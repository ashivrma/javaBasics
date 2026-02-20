public class magic {
    public static void main(String[] args) {
        int num=26;
        int sum=num;
        while(sum>9){
            int temp=sum;
            sum=0;
            while(temp>0){
                sum=sum+temp%10;
                temp=temp/10;
            }


        }
        if(sum==1){
            System.out.println("magic");
        
        }else{
            System.out.println("not magic");
        }
            
        


    }
}
