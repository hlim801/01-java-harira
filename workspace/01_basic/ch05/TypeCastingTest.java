package ch05;

public class TypeCastingTest {
    public static void main(String[] args){
        int a = 2100000000;
        double b = a;

        System.out.println(a + " ->" + b);

        double pi = 3.14;
        int p = (int)pi;

        System.out.println(pi+"->"+p);
    }
}
