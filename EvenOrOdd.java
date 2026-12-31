import java.util.Scanner;

public class EvenOrOdd {
    public static void main(String[] args) {
        Scanner var = new Scanner(System.in);
        System.out.println("Enter a Number :");
        int num  = var.nextInt();
        int n = num;
        int sum = 0;
        for(int i = 1;i<=n;i++){
          if(i%2==0){
            System.out.println(i + " Even Number");
           sum = sum +i;
          }
          else{
            System.out.println(i + " Odd Number");
              }
             

        }
        System.out.println("Sum Of All Even Numbers : "+sum);
    }
    
}
