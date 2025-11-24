import java.util.Scanner;
public class PigLatin {    
    public static String translateWord(String word) {
        if (word.length() <= 2) {
            return word;
        }
        return word.substring(1) +word.substring(0, 1)+"ay";
    }   
    public static String pigLatin(String msg) {
        String A = "";
        String B = "";        
        for (int i = 0; i < msg.length(); i++) {
            String ch = msg.substring(i, i + 1);
            if (ch.equals(" ")) {
                A = A + translateWord(B) + " ";
                B = "";
            } else {
                B = B + ch;
            }
        }        
        A = A+ translateWord(B);        
        return A;
    }    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String sentence = scanner.nextLine();        
        String translate = pigLatin(sentence);
        System.out.println(translate);
    }
}