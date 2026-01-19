
/**
 * Write a description of class Problem1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class approximatePI
{
    public static void main(String[] args){
        Fraction MILU = new Fraction(355,113);
        final double epsilon = Math.abs(Math.PI - MILU.toDouble());
        Fraction fraction = new Fraction(MILU);
        while(true){
            if(fraction.toDouble() > Math.PI){
                fraction.setDenom(fraction.getDenom()+1);
            }else{
                fraction.setNum(fraction.getNum()+1);
            }
            
            if(Math.abs(Math.PI - fraction.toDouble()) < epsilon){
                System.out.println(fraction.toString());
                break;
            }
        }
    }
   
}