
import java.io.File;
import java.util.Scanner;
import java.util.Stack;

public class Exercise20_11 {

    public static void main(String[] args) {

        // check if user entered file name
        if (args.length == 0) {
            System.out.println("Please enter a file name.");
            return;
        }

        File file = new File(args[0]);

        if (!file.exists()) {
            System.out.println("File does not exist.");
            return;
        }

        Stack<Character> symbols = new Stack<>();

        try {
            Scanner input = new Scanner(file);

            while (input.hasNextLine()) {
                String line = input.nextLine();

                for (int i = 0; i < line.length(); i++) {
                    char c = line.charAt(i);

                    // push opening symbols
                    if (c == '(' || c == '{' || c == '[') {
                        symbols.push(c);
                    }

                    // check closing symbols
                    if (c == ')' || c == '}' || c == ']') {

                        if (symbols.isEmpty()) {
                            System.out.println("Not matched.");
                            return;
                        }

                        char top = symbols.pop();

                        // check if correct pair
                        if (!match(top, c)) {
                            System.out.println("Not matched.");
                            return;
                        }
                    }
                }
            }

            // final check
            if (symbols.isEmpty()) {
                System.out.println("Matched.");
            } else {
                System.out.println("Not matched.");
            }

            input.close();

        } catch (Exception e) {
            System.out.println("Error reading file.");
        }
    }

    // method to check matching pairs
    public static boolean match(char open, char close) {

        if (open == '(' && close == ')') {
            return true;
        }
        if (open == '{' && close == '}') {
            return true;
        }
        if (open == '[' && close == ']') {
            return true;
        }

        return false;
    }
}
