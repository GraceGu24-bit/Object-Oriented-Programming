

public class Fraction
{
    // instance variables - replace the example below with your own
    private int numerator;
    private int denominator;
    
    public Fraction(){
        numerator = 1;
        denominator = 1;
        while(numerator == 0 || denominator == 0 || numerator == denominator){
            numerator = (int) (Math.random() * 100);
            denominator = (int) (Math.random() * 100);
        }
    }
    
    public Fraction(int num, int denom){
        this.setNum(num);
        this.setDenom(denom);
        this.reduce();
    }
    
    public Fraction(String fract){
        String[] numbers = fract.split("/");
        try{
            this.setNum(Integer.parseInt(numbers[0]));
            this.setDenom(Integer.parseInt(numbers[1]));
            this.reduce();
        }catch(Exception e){
            numerator = 1;
            denominator = 1;
            System.out.println("Invalid input, so I set it to one");
        }
    }
    
    public Fraction(Fraction fract){
        numerator = fract.getNum();
        denominator = fract.getDenom();
        this.reduce();
    }
    
    public int getNum(){
        return numerator;
    }
    
    public int getDenom(){
        return denominator;
    }
    
    public String toString(){
        return numerator + "/" + denominator;
    }
    
    public double toDouble(){
        return (double) numerator/denominator;
    }
    
    public void reduce(){
        int GCF = GCF(numerator, denominator);
        numerator /= GCF;
        denominator /= GCF;
    }
    
    public void setNum(int num){
        numerator = num;
    }
    
    public void setDenom(int num){
        if(num!=0){
            denominator = num;
        }else{
            denominator = 1;
            System.out.println("Hey, you can't put zero in the denominator. I set it to one");
        }
    }
    
    static Fraction multiply(Fraction frac1, Fraction frac2){
        return new Fraction(frac1.getNum() * frac2.getNum(), frac1.getDenom() * frac2.getDenom());
    }
    
    static Fraction divide(Fraction frac1, Fraction frac2){
        if(frac2.getNum() == 0){ 
            System.out.println("CAN'T DIVIDE BY ZERO");
            return null;
        }
        return new Fraction(frac1.getNum() * frac2.getDenom(), frac1.getDenom() * frac2.getNum());
    }
    
    static Fraction add(Fraction frac1, Fraction frac2){
        Fraction frac = new Fraction(frac1.getNum() * frac2.getDenom() + frac2.getNum() * frac1.getDenom(), frac1.getDenom() * frac2.getDenom());
        frac.reduce();
        return frac;
    }
    
    static Fraction subtract(Fraction frac1, Fraction frac2){
        Fraction frac = new Fraction(frac1.getNum() * frac2.getDenom() - frac2.getNum() * frac1.getDenom(), frac1.getDenom() * frac2.getDenom());
        frac.reduce();
        return frac;
    }
    
    public boolean equals(Fraction f){
        if(numerator == f.getNum() && denominator == f.getDenom()) return true;
        return false;
    }
    
    private int GCF(int num1, int num2){
        if(num1 == num2){
            return num1;
        }
        
        if(num1 <= 0 || num2 <= 0){
            return 1;
        }
        
        int a = Math.min(num1, num2);
        int b = Math.max(num1, num2) - a;
        return GCF(a, b);
    }
    
}