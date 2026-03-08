import java.util.Random;     
import java.util.Scanner;  

public class Lab2_Variant9 { 

    public static void main(String[] args) { 

        Random rnd = new Random();                  

        int twoDigit = rnd.nextInt(90) + 10;    
        int threeDigit = rnd.nextInt(900) + 100;

        String s2 = String.valueOf(twoDigit);
        String s3 = String.valueOf(threeDigit);

        int sum2 = sumDigitsFromString(s2);
        int sum3 = sumDigitsFromString(s3);

        int diff = sum2 - sum3;

        System.out.println("Two-digit: " + twoDigit); 
        System.out.println("Three-digit: " + threeDigit); 
        System.out.println("Difference of digit sums (two - three): " + diff);

        String text =
                "It is great to study at the university.\n" +                
                "You learn new things every day and grow as a person!\n" +   
                "When you study regularly, you feel more confident.\n" +    
                "Is it easy? Not always, but it is worth it.";

        System.out.println("\nText BEFORE:\n" + text); 

        Scanner scanner = new Scanner(System.in);  

        System.out.print("\nEnter k: ");
        int k = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter string to insert: ");
        String insert = scanner.nextLine(); 

        System.out.println("\nInput parameters:");
        System.out.println("k = " + k); 
        System.out.println("insert = \"" + insert + "\"");

        String modified = insertAfterKInEachSentence(text, k, insert);

        System.out.println("\nText AFTER:\n" + modified); 

        scanner.close(); 
    }

   
    private static int sumDigitsFromString(String s) { 
        int sum = 0;                                  

        for (int i = 0; i < s.length(); i++) {        
            char c = s.charAt(i);
            sum += (c - '0');
        }

        return sum;
    }

    private static String insertAfterKInEachSentence(String text, int k, String insert) {
        StringBuilder result = new StringBuilder();
        StringBuilder sentence = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            sentence.append(ch);

            if (ch == '.' || ch == '!' || ch == '?') {
                result.append(processSentence(sentence.toString(), k, insert));
                sentence.setLength(0);
            }
        }

        if (sentence.length() > 0) {
            result.append(processSentence(sentence.toString(), k, insert));
        }

        return result.toString();
    }

    private static String processSentence(String s, int k, String insert) {
        char last = s.charAt(s.length() - 1); 
        boolean endMark = (last == '.' || last == '!' || last == '?');

        String body = endMark ? s.substring(0, s.length() - 1) : s;
        String mark = endMark ? String.valueOf(last) : "";

        int pos = Math.min(k, body.length());
        
        return body.substring(0, pos) + insert + body.substring(pos) + mark;
    }
}