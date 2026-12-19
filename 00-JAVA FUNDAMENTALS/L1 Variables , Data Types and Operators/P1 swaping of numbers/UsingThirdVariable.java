public class UsingThirdVariable {
    class ArithmaticSwap {
    public static void main (String[]args){
        int a = 20 , b = 30 ;
        System.out.println("a : " + a);
        System.out.println("b : " + b);
        
        int temp = b; 
        b = a;
        a = temp ;

        System.out.println("a swapped :" + a);
        System.out.print("b swapped : " + b);
    }
}
    
}
