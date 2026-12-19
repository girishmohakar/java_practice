public class bitwiseSwap {
    
class ArithmaticSwap {
    public static void main (String[]args){
        int a = 20 , b = 30 ;
        System.out.println("a : " + a);
        System.out.println("b : " + b);

        a = a ^ b; //a = 50
        b = a ^ b ; //b = 20
        a = a ^ b ; // a = 30

        System.out.println("a swapped :" + a);
        System.out.print("b swapped : " + b);
    }
}
    
}
