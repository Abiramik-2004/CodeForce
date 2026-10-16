import java.util.*;
public class Binary_Conversion{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();
        String s="";
        while(n>0){
            int rem=n%2;
            n=n/2;
            s=rem+s;
        }
        System.out.println(s);
    }
}