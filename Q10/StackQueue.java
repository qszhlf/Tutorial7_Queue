import java.util.Scanner;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class StackQueue {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = Integer.parseInt(input.nextLine().trim());

        for (int i = 0; i < t; i++) {
            String line = input.nextLine();
            Stack<Character> stack = new Stack<>();
            Queue<Character> queue = new LinkedList<>();

            for (char ch : line.toCharArray()) {
                if (Character.isLetter(ch)) {
                    stack.push(ch);
                } else if (ch == '*' && !stack.isEmpty()) {
                    queue.add(stack.pop());
                }
            }

            // Display stack from top to bottom.
            StringBuilder result = new StringBuilder("[ ");
            while (!stack.isEmpty()) {
                result.append(stack.pop()).append(' ');
            }
            result.append("] [ ");

            // Display queue from front to rear.
            while (!queue.isEmpty()) {
                result.append(queue.remove()).append(' ');
            }
            result.append(']');
            System.out.println(result);
        }
        input.close();
    }
}
