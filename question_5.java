
/**
 * Write a description of class question_5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class question_5
{  public static void main(String[] args) {
        for(int i = 1; i <= 5; i++) {      
            for(int a= 5; a > i; a--) {    
                System.out.print(" ");
            }
            for(int j = 1; j <= i; j++) {   
                System.out.print(j);
            }
            System.out.println();
        }
    }
    }
