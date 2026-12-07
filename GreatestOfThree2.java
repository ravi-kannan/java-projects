import java.util.Scanner;
public class GreatestOfThree2{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter the firstnumber");
        int a=sc.nextInt();
        System.out.print("enter the second number");
        int b=sc.nextInt();
        System.out.print("enter the third number");
        int c=sc.nextInt();
        if(a>=b && a>=c){
            System.out.println("greatest number is" +a);
        }else if(b>=a && b>=c){
            System.out.println("greatest number is :" +b);
        }else {
            System.out.println("greater number is :" +c);
        }
        sc.close();
    }
}