import java.util.*;
import java.io.*;
public class PalindromicString {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String text;
        text=sc.nextLine();
        boolean equal=true;
        for(int i=0;i<text.length()/2;i++)
        {
            if(text.charAt(i)!=text.charAt(text.length()-i-1))
            {
                equal=false;
            }
        }
        if(equal)
            System.out.println("YES");
        else
            System.out.println("NO");
    }
}
