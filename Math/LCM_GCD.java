import java.util.Scanner;

public class LCM_GCD {
    public static int gcd(int a,int b){
        while(b!=0){
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    public static int lcm(int a,int b){
        return (a * b) / gcd(a,b);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the First Number : ");
        int num1 = sc.nextInt();

        System.out.println("Enter the Second Number : ");
        int num2 = sc.nextInt();

        int gcdResult = gcd(num1,num2);
        int lcmResult = lcm(num1,num2);

        System.out.println("GCD of "+ num1 + "and "+ num2 + " is "+gcdResult);
        System.out.println("LCM of " + num1 + " and " + num2 + " is: " + lcmResult);
    }
}
