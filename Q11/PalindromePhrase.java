import java.util.Scanner;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Locale;

public class PalindromePhrase {
    public static boolean isPalindrome(String phrase) {
        Stack<Character> stack = new Stack<>();
        Queue<Character> queue = new LinkedList<>();

        // Ignore case, spaces and punctuation; retain letters and digits.
        for (char ch : phrase.toLowerCase(Locale.ROOT).toCharArray()) {
            if (Character.isLetterOrDigit(ch)) {
                stack.push(ch);
                queue.add(ch);
            }
        }

        // Stack reads backwards; queue reads forwards.
        while (!queue.isEmpty()) {
            if (!stack.pop().equals(queue.remove())) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = Integer.parseInt(input.nextLine().trim());
        for (int i = 0; i < t; i++) {
            String phrase = input.nextLine();
            System.out.println(isPalindrome(phrase) ? "Yes" : "No");
        }
        input.close();
    }
}
