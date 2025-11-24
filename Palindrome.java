import java.util.Scanner;
public class Palindrome {
    public static boolean isPalindrome(String str) {
        String notLetters = ",.:;()[]{}!@#$%^&* ";
        
        String cleaned = "";
        for (int i = 0; i < str.length(); i++) {
            String cChar = str.substring(i, i + 1);
            if (!notLetters.contains(cChar)) {
                
                cleaned += cChar.toLowerCase();
            }
        }
        for (int i = 0; i<cleaned.length() / 2; i++) {
            if (!cleaned.substring(i, i + 1).equals(cleaned.substring(cleaned.length()- 1 - i, cleaned.length() - i))) {
                return false;}
                
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String imput = scanner.nextLine();
        if (isPalindrome(imput)) {
            System.out.println("A palindrome!!!");
        } else {
            System.out.println("Not a palindrome!!!");
        }
    }
}