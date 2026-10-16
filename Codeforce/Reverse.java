import java.util.*;
public class Reverse{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the String:");
        String s=sc.nextLine();
        String res="";
        for(int i=s.length()-1;i>=0;i--){
            char c=s.charAt(i);
            res+=c;
        }
        System.out.println(res);
    }
}