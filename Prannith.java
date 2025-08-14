import java.util.Scanner;
public class Prannith {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Questions and Answers stored in arrays
        String[] questions = {
            "1. Keyword used to inherit a class in Java?\n",
            "2. Default value of boolean in Java? \n",
            "3. Smallest integer data type in Java?\n",
            "4. Method that starts program execution?\n",
            "5. Package where Scanner class is found?\n"
        };

        String[] options = {
            " A) extends\n B) inherit\n C) exhibit\n D) Extend\n",
            " A) true\n B) none\n C) False\n D) false\n" ,
            " A) bit\n B) kilobyte\n C) byte\n D) each\n",
            " A) main\n B) display\n C) show\n D) print\n",
            " A) util\n B) IOStream\n C) Buffer\n D) Pack2 \n"
        };

        char[] answers = {'A', 'D', 'A', 'A', 'A'}; // Correct answers
        int score = 0;

        System.out.println("----- Simple Quiz -----");

        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);
            System.out.println(options[i]);
            System.out.print("Your answer: ");
            char userAns = Character.toUpperCase(sc.next().charAt(0));

            // Using switch case to check answers
            switch (userAns) {
                case 'A':
                case 'B':
                case 'C':
                case 'D':
                    if (userAns == answers[i]) {
                        System.out.println(" Correct!");
                        score++;
                    } else {
                        System.out.println(" Wrong! Correct answer: " + answers[i]);
                    }
                    break;
                default:
                    System.out.println("Invalid option! No points awarded.");
            }
            System.out.println();
        }

        System.out.println("Your final score: " + score + "/" + questions.length);
        sc.close();
    }
}
    

