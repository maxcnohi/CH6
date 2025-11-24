import java.util.Scanner;
public class Binary {
    
    public static String convertToBinary(int num) {
        String b = "";
        while (num > 0) {
            int A = num % 2;
            b = A + b;
            num = num/ 2;
        }
        return b;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a positive integer:");
        int number = scanner.nextInt();
        String results = convertToBinary(number);
        System.out.println("Binary:" + results);
    }
}