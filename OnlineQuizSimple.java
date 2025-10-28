import java.util.Scanner;

public class OnlineQuizSimple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Array of questions
        String[] questions = {
            "1. What is the size of int in Java?",
            "2. Which keyword is used to inherit a class in Java?",
            "3. Which method is the entry point of any Java program?",
            "4. Which of these is not a Java feature?",
            "5. What is the extension of Java bytecode files?"
        };

        // Options for each question
        String[][] options = {
            {"A. 2 bytes", "B. 4 bytes", "C. 8 bytes", "D. 16 bytes"},
            {"A. this", "B. super", "C. extends", "D. implements"},
            {"A. start()", "B. main()", "C. run()", "D. execute()"},
            {"A. Object-oriented", "B. Platform independent", "C. Pointers", "D. Secure"},
            {"A. .java", "B. .class", "C. .jar", "D. .exe"}
        };

        // Correct answers
        char[] answers = {'B', 'C', 'B', 'C', 'B'};

        int score = 0;

        System.out.println("===== Welcome to the Online Java Quiz =====\n");

        // Loop through questions
        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);
            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.print("Enter your answer (A/B/C/D): ");
            char userAnswer = sc.next().toUpperCase().charAt(0);

            if (userAnswer == answers[i]) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: " + answers[i] + "\n");
            }
        }

        // Display result
        System.out.println("===== Quiz Completed =====");
        System.out.println("Your Score: " + score + "/" + questions.length);

        // Feedback based on score
        if (score == questions.length) {
            System.out.println("🏆 Excellent! You got all answers right!");
        } else if (score >= 3) {
            System.out.println("👍 Good Job! Keep improving!");
        } else {
            System.out.println("😅 Better luck next time!");
        }

        sc.close();
    }
}