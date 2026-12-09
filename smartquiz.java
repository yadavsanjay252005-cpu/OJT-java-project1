package com.First;

import java.util.*;

// Question class
class Question {

    private String question;
    private String[] options;
    private int answer;
    private String level;

    // Constructor
    Question(String question, String[] options, int answer, String level) {
        this.question = question;
        this.options = options;
        this.answer = answer;
        this.level = level;
    }

    // Getter methods
    public String getQuestion() {
        return question;
    }

    public String[] getOptions() {
        return options;
    }

    public int getAnswer() {
        return answer;
    }

    public String getLevel() {
        return level;
    }
}

// Player class
class Player {

    private String name;
    private int score;
 
    // Constructor
    Player(String name, int score) {
        this.name = name;
        this.score = score;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    // Display player details
    public void display() {
        System.out.println(name + " - " + score);
    }
}

// Main class 
public class mainn{

    static Scanner sc = new Scanner(System.in);

    // Collection Framework
    static ArrayList<Question> questions = new ArrayList<>();
    static ArrayList<Player> players = new ArrayList<>();

    // Add questions
    public static void addQuestions() {

        // EASY
        questions.add(new Question(
            "Which keyword creates an object?",
            new String[]{"class", "new", "static", "void"}, 2, "Easy"));

        questions.add(new Question(
            "Which method is the entry point of Java?",
            new String[]{"start()", "run()", "main()", "init()"}, 3, "Easy"));

        questions.add(new Question(
            "Which data type stores true or false?",
            new String[]{"int", "boolean", "char", "String"}, 2, "Easy"));

        questions.add(new Question(
            "Which symbol ends a Java statement?",
            new String[]{".", ",", ";", ":"}, 3, "Easy"));

        questions.add(new Question(
            "Which language is used for Android development?",
            new String[]{"Java", "HTML", "CSS", "SQL"}, 1, "Easy"));

        questions.add(new Question(
            "Which keyword is used to inherit a class?",
            new String[]{"this", "super", "extends", "implements"}, 3, "Easy"));

        // MEDIUM
        questions.add(new Question(
            "Which collection allows duplicate elements?",
            new String[]{"Set", "ArrayList", "HashSet", "TreeSet"}, 2, "Medium"));

        questions.add(new Question(
            "Which interface stores key-value pairs?",
            new String[]{"List", "Set", "Map", "Queue"}, 3, "Medium"));

        questions.add(new Question(
            "Which block is always executed?",
            new String[]{"try", "catch", "finally", "throw"}, 3, "Medium"));

        questions.add(new Question(
            "Which method compares two strings by content?",
            new String[]{"==", "equals()", "compare()", "check()"}, 2, "Medium"));

        questions.add(new Question(
            "Which collection follows FIFO?",
            new String[]{"Stack", "Queue", "Set", "Map"}, 2, "Medium"));

        questions.add(new Question(
            "Which keyword is used for inheritance?",
            new String[]{"final", "extends", "private", "static"}, 2, "Medium"));

        // HARD
        questions.add(new Question(
            "Which concept hides internal implementation?",
            new String[]{"Inheritance", "Encapsulation",
                          "Polymorphism", "Loop"}, 2, "Hard"));

        questions.add(new Question(
            "Which collection does not allow duplicate elements?",
            new String[]{"ArrayList", "LinkedList",
                          "HashSet", "Vector"}, 3, "Hard"));

        questions.add(new Question(
            "Which keyword prevents method overriding?",
            new String[]{"static", "final", "public", "void"}, 2, "Hard"));

        questions.add(new Question(
            "Which package contains ArrayList?",
            new String[]{"java.io", "java.util",
                         "java.lang", "java.sql"}, 2, "Hard"));

        questions.add(new Question(
            "Which OOP concept allows the same method name with different parameters?",
            new String[]{"Inheritance", "Encapsulation",
                          "Method Overloading", "Abstraction"}, 3, "Hard"));

        questions.add(new Question(
            "Which interface is the parent of List and Set?",
            new String[]{"Collection", "Map",
                         "Comparator", "Runnable"}, 1, "Hard"));
    }

    // Start quiz
    public static void startQuiz(String name, String level,
                                 boolean negativeMarking) {

        ArrayList<Question> selected = new ArrayList<>();

        // Select questions according to level
        for (Question q : questions) {
            if (q.getLevel().equalsIgnoreCase(level)) {
                selected.add(q);
            }
        }

        // Randomize questions
        Collections.shuffle(selected);

        int score = 0;
        int correct = 0;
        int wrong = 0;
        int skipped = 0;

        System.out.println("\n========== QUIZ STARTED ==========");

        for (int i = 0; i < 5; i++) {

            Question q = selected.get(i);

            System.out.println("\nQ" + (i + 1) + ". " + q.getQuestion());

            String[] options = q.getOptions();

            for (int j = 0; j < options.length; j++) {
                System.out.println((j + 1) + ". " + options[j]);
            }

            System.out.print("Enter answer (1-4, 0 to skip): ");
            int choice = sc.nextInt();

            if (choice == 0) {

                skipped++;

            } else if (choice == q.getAnswer()) {

                score = score + 4;
                correct++;

                System.out.println("Correct Answer!");

            } else if (choice >= 1 && choice <= 4) {

                wrong++;

                if (negativeMarking) {
                    score = score - 1;
                }

                System.out.println("Wrong Answer!");
                System.out.println("Correct answer: "
                    + options[q.getAnswer() - 1]);

            } else {

                skipped++;
                System.out.println("Invalid choice! Question skipped.");
            }
        }

        // Display result
        System.out.println("\n========== QUIZ RESULT ==========");
        System.out.println("Student Name: " + name);
        System.out.println("Difficulty: " + level);
        System.out.println("Correct Answers: " + correct);
        System.out.println("Wrong Answers: " + wrong);
        System.out.println("Skipped Questions: " + skipped);
        System.out.println("Final Score: " + score + "/20");

        // Store result
        players.add(new Player(name, score));
    }

    // Leaderboard
    public static void showLeaderboard() {

        if (players.isEmpty()) {
            System.out.println("\nNo results available!");
            return;
        }

        // Sort players by score
        Collections.sort(players, new Comparator<Player>() {

            public int compare(Player p1, Player p2) {
                return p2.getScore() - p1.getScore();
            }
        });

        System.out.println("\n========== LEADERBOARD ==========");

        for (int i = 0; i < players.size(); i++) {
            System.out.print((i + 1) + ". ");
            players.get(i).display();
        }
    }

    // Main method
    public static void main(String[] args) {

        addQuestions();

        System.out.println("================================");
        System.out.println("       SMART QUIZ SYSTEM");
        System.out.println("================================");

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        int choice;

        do {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Start Quiz");
            System.out.println("2. View Leaderboard");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\nSelect Difficulty:");
                    System.out.println("1. Easy");
                    System.out.println("2. Medium");
                    System.out.println("3. Hard");

                    System.out.print("Enter difficulty: ");
                    int levelChoice = sc.nextInt();

                    String level;

                    if (levelChoice == 1) {
                        level = "Easy";
                    } else if (levelChoice == 2) {
                        level = "Medium";
                    } else if (levelChoice == 3) {
                        level = "Hard";
                    } else {
                        System.out.println("Invalid difficulty!");
                        break;
                    }

                    System.out.println("\nNegative Marking:");
                    System.out.println("1. Enable");
                    System.out.println("2. Disable");

                    System.out.print("Enter choice: ");
                    int negativeChoice = sc.nextInt();

                    boolean negativeMarking = (negativeChoice == 1);

                    startQuiz(name, level, negativeMarking);

                    break;

                case 2:

                    showLeaderboard();

                    break;

                case 3:

                    System.out.println("Thank you for using Smart Quiz System!");

                    break;

                default:

                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);

        sc.close();
    }
  }
