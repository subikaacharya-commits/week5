import java.util.Scanner;

/**
 * Write a description of class no9 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class no9
{public static void main (String [] args){
    Scanner scan =new Scanner (System.in);
    int number =scan.nextInt();
    System.out.println("Enter a number:");
    int reverse=0;
    int original =number ;
    while(number!=0){
        int digit =number%10;
        reverse = reverse * 10 + digit;
        number/=10;
    }
    System.out.println("The original no is:" +original);
    System.out.println("The reversed no is:" +reverse);
}}