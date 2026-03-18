import java.util.*;

public class Guess_game {

    static String input(String prompt) {
        System.out.print(prompt);
        return new Scanner(System.in).nextLine();
    }

    public static void main(String[] args) {
        System.out.println("Welcome! Let's play a guess game!");
        Random random = new Random();
        int randint = random.nextInt(100);
        for (int i = 0; i < 5; i++) {
            String input_num = input("Enter a number between 1 and 100: ");

            int parsed_input = Integer.parseInt(input_num);
            if (parsed_input == randint) {
                System.out.println("You Got it!");
                break;
            } else if (parsed_input > randint) {
                System.out.println("Think of a smaller number");
            } else if (parsed_input < randint) {
                System.out.println("Think of a larger number");
            } else {
                System.out.println("An error encounterd");
            }
        }
        System.out.println("The number was: " + randint);
    }
}
