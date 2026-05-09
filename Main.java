import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a=10;

        obj ob = new obj();
        int result=ob.add(12, 13);
        System.out.println(result);
        System.out.println(ob.add(42, 8));
    }
    
}
