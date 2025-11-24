import java.util.Scanner;
public class ppap {    
    public static String ppap(String str) {
        int A = str.indexOf("I have a ") + 9; 
        int B = str.indexOf(",");
        String ob1 = str.substring(A, B);
        
        int secondS = str.indexOf("I have a ", B) + 9;
        String ob2 = str.substring(secondS);
        String capitalizedOb2 = ob2.substring(0, 1).toUpperCase() + ob2.substring(1);
        return "Uh!" + capitalizedOb2 + " " + ob1 + ".";
    }
    public static void main(String[] args) {
        System.out.println(ppap("I have a pointer, I have a null"));
        System.out.println(ppap("I have a scholar, I have a AP"));
    }
}