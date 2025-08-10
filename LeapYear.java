import java.io.*;
import java.lang.*;
import java.util.*;
public class LeapYear
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int end=0,start=0;
        System.out.println("Enter the Start year to find leap year");
        start=sc.nextInt();
        System.out.println("Enter the End year to find leap year");
        end=sc.nextInt();
        for(int i=start;i<=end;i++)
        {
        if(i%4==0)
        {
            System.out.println(" "+i+" Leap year\n");
        }
        else
        {
            System.out.println(" "+i+" Not a Leap year\n");
        }
        }
    }
}