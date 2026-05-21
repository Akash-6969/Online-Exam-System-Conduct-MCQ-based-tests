import java.util.Scanner;

class Question {
    String question;
    String option1, option2, option3, option4;
    int correctAnswer;

    Question(String question, String option1, String option2,
             String option3, String option4, int correctAnswer) {

        this.question = question;
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.option4 = option4;
        this.correctAnswer = correctAnswer;
    }

    void displayQuestion() {
        System.out.println("\n" + question);
        System.out.println("1. " + option1);
        System.out.println("2. " + option2);
        System.out.println("3. " + option3);
        System.out.println("4. " + option4);
    }

    boolean checkAnswer(int answer) {
        return answer == correctAnswer;
    }
}

public class OnlineExamSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Question[] questions = {
            new Question(
                "1. Which package is used for JDBC in Java?",
                "java.sql",
                "java.jdbc",
                "java.io",
                "java.net",
                1
            ),

            new Question(
                "2. Which method is used to load JDBC driver?",
                "getConnection()",
                "executeQuery()",
                "Class.forName()",
                "DriverManager()",
                3
            ),

            new Question(
                "3. Which component is used to connect Java with Database?",
                "Servlet",
                "JDBC",
                "Applet",
                "JSP",
                2
            ),

            new Question(
                "4. Which SQL statement is used to fetch data?",
                "INSERT",
                "DELETE",
                "UPDATE",
                "SELECT",
                4
            ),

            new Question(
                "5. Which object is used to read user input?",
                "Reader",
                "Scanner",
                "Input",
                "Buffer",
                2
            )
        };

        int score = 0;

        System.out.println("===== ONLINE EXAM SYSTEM =====");
        System.out.println("Subject: Advance Java");

        for (Question q : questions) {

            q.displayQuestion();

            System.out.print("Enter your answer (1-4): ");
            int answer = sc.nextInt();

            if (q.checkAnswer(answer)) {
                System.out.println("Correct Answer ✅");
                score++;
            } else {
                System.out.println("Wrong Answer ❌");
            }
        }

        System.out.println("\n===== RESULT =====");
        System.out.println("Total Questions : " + questions.length);
        System.out.println("Correct Answers : " + score);
        System.out.println("Wrong Answers   : " + (questions.length - score));
        System.out.println("Final Score     : " + score + "/" + questions.length);

        sc.close();
    }
}
