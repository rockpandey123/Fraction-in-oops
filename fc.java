

class Fraction{

   

    public static int gcd( int num, int den){
        int min = Math.min(num,den);
        for(int i = min; i>=1; i--){
            if(num % i == 0 && den % i == 0){
                return i;
            }
        }
        return min;

    }
    int num;
    int den;
    Fraction(int num, int den){
        this.num = num;
        this.den = den;
        simplify();

    }
    int add(int num, int den){
        return 0;
    }

    public void simplify(){
        int hcf = gcd(num,den);
            num /= hcf;
            den /= hcf;
        
        
    }
}


class fc{

     public static Fraction add(Fraction f1, Fraction f2){

        int numerator = f1.num * f2.den + f1.den * f2.num;
        int denomenator = f1.den * f2.den;
        Fraction f3 = new Fraction(numerator,denomenator);
        return f3;
    }

    public static Fraction mul(Fraction f1, Fraction f2){
        int n = f1.num * f2.num;
        int d = f1.den * f2.den;
        Fraction f4 = new Fraction(n,d);
        return f4;
    }
    
    public static void main(String[] ram){

        Fraction f1 = new Fraction(35,21);
        System.out.println(f1.num + "/" +f1.den );
        Fraction f2 = new Fraction(7,3);
        System.out.println(f2.num + "/" +f2.den );
        Fraction f3 = add(f1,f2);
        System.out.println(f3.num + "/" +f3.den );
        Fraction f4 = mul(f1,f2);
        System.out.println(f4.num + "/" +f4.den );

    }
}