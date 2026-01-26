import java.util.*;

public class Learn{
    public static void main(String[] args){
        System.out.println("");
        System.out.println("------------------------------");
        System.out.println("---------Padhai Start---------");
        System.out.println("------------------------------");

        int a = 10;
        int b = 5;

        System.out.println("");
        System.out.println("if a = 10 and b = 5");
        System.out.println("");
        System.out.print("The sum of a and b is ");
        System.out.println(a+b);
        System.out.print("The difference of a and b is ");
        System.out.println(a-b);
        System.out.print("The division of a by b is ");
        System.out.println(a/b);
        System.out.print("The multiplication of a and b is ");
        System.out.println(a*b);
        System.out.print("The module of a to b is ");
        System.out.print(a&b);
        System.out.println(" because the remainder is 0.");
        System.out.println("");
        System.out.println("We have studied arithmetic operators in the above section, for variables, datatypes please take references from the notes.");

        // initializing the scanner or inputs
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        System.out.println(name);

        sc.close();
    }
}