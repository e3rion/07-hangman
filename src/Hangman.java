import java.util.Scanner;
import java.util.Random;

public class Hangman {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] wordList = {"hajvan", "idiot", "musala", "mustard", "benzine", "mercedes", "ardru", "lazim", "momi",
                "shpaj", "moca", "bubi", "lopa", "jorgan", "bukuri", "martohu", "belet", "cullet", "dyqani", "familja"};

        while (true) {
            String secretWord = wordList[random.nextInt(wordList.length)];

            char[] progress = new char[secretWord.length()];
            for (int i = 0; i < progress.length; i++) {
                progress[i] = '_';
            }
            int wrongLeft = 6;
            StringBuilder guessed = new StringBuilder();

            while (wrongLeft > 0 && !isWordGuessed(progress)) {
                showProgress(progress);
                System.out.println("Wrong guesses left: " + wrongLeft);
                System.out.println("Guessed letters: " + guessed);
                String guess = readGuess(scanner);
                if (guessed.indexOf(guess) != -1) {
                    System.out.println("You have already guessed that letter !");
                    continue;
                }
                guessed.append(guess);
                boolean correct = revealLetter(secretWord, progress, guess.charAt(0));

                if (!correct) {
                    System.out.println("Wrong !");
                    wrongLeft--;
                }

            }
            if (isWordGuessed(progress)) {
                System.out.println("You won ! The word was: " + secretWord);
            } else {
                System.out.println("You lost ! The word was: " + secretWord);
            }
            System.out.println("Play again? (y/n)");
            String answer = scanner.nextLine().trim().toLowerCase();
            if (!answer.equals("y")) {
                break;
            }

        }
        scanner.close();
    }

    public static void showProgress(char[] letters) {
        for (int i = 0; i < letters.length; i++) {
            System.out.print(letters[i] + " ");
        }
        System.out.println();
    }

    public static boolean isWordGuessed(char[] letters) {
        for (int i = 0; i < letters.length; i++) {
            if (letters[i] == '_') {
                return false;
            }
        }
        return true;
    }

    public static String readGuess(Scanner scanner) {
        while (true) {

            System.out.print("Guess a letter: ");
            String input;
            input = scanner.nextLine().trim().toLowerCase();

            if (input.length() == 1 && Character.isLetter(input.charAt(0))) {
                return input;
            }
            System.out.print("Please type a single letter. ");
        }
    }

    public static boolean revealLetter(String word, char[] letters, char letter) {
        boolean found = false;
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == letter) {
                letters[i] = letter;
                found = true;
            }
        }
        return found;
    }


}
