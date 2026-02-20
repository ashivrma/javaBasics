/*public class pattern {
    public static void main(String[] args) {
        
        for(int i=1;i<=5; i++){ //for rows
            for(int j=1;j<=i;j++){ // for columns
                System.out.print("*");// colm me jitna i hai ..utna print kr dega 

            }
            System.out.println("");// jo empty spaces hai..usme null print karega thats why its space printed 
        }
    }
    
}*/
/*public class pattern {
    public static void main(String[] args) {
        
        for(int i=5;i>=1; i--){ //for rows
            for(int j=1;j<=i;j++){ // for columns
                System.out.print("*");// colm me jitna i hai ..utna print kr dega 

            }
            System.out.println("");// jo empty spaces hai..usme null print karega thats why its space printed 
        }
    }
    
}*/
/*public class pattern { //for multiple for 5 
    public static void main(String[] args) {
        
        for(int i=1;i<=5; i++){ //for rows
            for(int j=1;j<=5;j++){ // for columns
                System.out.print("*");// colm me jitna i hai ..utna print kr dega 

            }
            System.out.println("");// jo empty spaces hai..usme null print karega thats why its space printed 
        }
    }
    
}*/

/*public class pattern {
    public static void main(String[] args) {
        
        for(int i=1;i<=5; i++){ //for rows
            for(int j=1;j<=5;j++){
                if(i==1 || i==5 || j==1|| j==5){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
                
            }
            System.out.println("");// jo empty spaces hai..usme null print karega thats why its space printed 
        }
    }
    
}*/
/*public class pattern { // hollow sq
    public static void main(String[] args) {
        
       for(int i=1; i<=5;i++){
        System.out.print("*");
       }
       System.out.println();
       for(int i=1; i<=3; i++){
        System.out.print("*");
        for(int j=1;j<=3;j++){
            System.out.print(" ");
        }
        System.out.println("*");
       }
       for(int i=1;i<=5;i++){
        System.out.print("*");
       }


    }
    
}*/

public class pattern {
    public static void main(String[] args) {
        for(int i=1;i<=3;i++){
            for(int j=1;j<=9 ; j++){
                if((i==1 && j%4==3)|| (i==2 && j%2==0)|| (i==3 && j%4==1)){
                    System.out.print("*");
                }else{
                    System.out.print(" ");
                }
                
            }
                System.out.println();

            }
        }
        
        
       
}
    
