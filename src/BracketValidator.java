import java.util.ArrayDeque;
import java.util.Deque;

public class BracketValidator {

    public static boolean isBalanced(String s) {

        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {

            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            }

            else if (c == ')' || c == ']' || c == '}') {

                if (stack.isEmpty()) {
                    return false;
                }

                char last = stack.pop();

                if ((c == ')' && last != '(') ||
                        (c == ']' && last != '[') ||
                        (c == '}' && last != '{')) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }
}