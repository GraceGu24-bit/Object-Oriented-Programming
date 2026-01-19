
/**
 * Write a description of class FractionQuiz here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
public class FractionQuiz
{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Let the Fraction Quiz Begin. Answers should be in lowest terms. Good luck!");
        System.out.println();
        
        int win = 0;
        int total = 0;
        
        while(true){
            Fraction a = new Fraction();
            Fraction b = new Fraction();
            Fraction answer = Fraction.add(a, b);
            int decide = (int) (Math.random() * 4);
            if(decide == 1){
                answer = Fraction.subtract(a,b);
                System.out.println(a.toString() + " - " + b.toString() + " = ");
            }else if(decide == 2){
                answer = Fraction.multiply(a,b);
                System.out.println(a.toString() + " * " + b.toString() + " = ");
            }else if(decide == 3){
                answer = Fraction.divide(a,b);
                System.out.println(a.toString() + " / " + b.toString() + " = ");
            }else{
                System.out.println(a.toString() + " + " + b.toString() + " = ");
            }
            
            String input = s.nextLine();
            if(input.equals("quit")){
                System.out.println();
                break;
            }else{
                if(input.equals(answer.toString())){
                    System.out.println("Correct!");
                    System.out.println();
                    win++;
                }else{
                    System.out.println("Wrong, the answer was " + answer.toString());
                    System.out.println();
                }
                
                total++;
            }
        }
        
        System.out.println("Your win/total ratio was " + win + "/" + total + ", for a score of " + (int) ((double)win/total*100) + " percent!");
    }
}