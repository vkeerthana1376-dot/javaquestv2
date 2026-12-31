package Javaquest1;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.sql.SQLException;

public class Main extends Application {

    private Stage stage;

    @Override
    public void start(Stage stage) {
        Database.initialize();

        this.stage = stage;
        stage.setTitle("Java Quest");

        showLogin();
        stage.show();
    }

    // LOGIN SCREEN
    private void showLogin() {
        VBox card = createCard();

        Label logo = createLogo();
        Label title = createTitle("Welcome back");
        Label subtitle = createSubtitle(
                "Login to continue your Java Quest");

        TextField username = new TextField();
        username.setPromptText("Enter username");
        styleInput(username);

        PasswordField password = new PasswordField();
        password.setPromptText("Enter password");
        styleInput(password);

        Button loginButton = createButton("Login");
        Label message = createMessage();

        loginButton.setOnAction(e -> {
            String user = username.getText().trim();
            String pass = password.getText();

            message.setStyle("-fx-text-fill: #fca5a5;");

            if (user.isEmpty() || pass.isEmpty()) {
                message.setText("Please enter both fields.");
                return;
            }

            try {
                if (Database.loginUser(user, pass)) {
                    showDashboard(user);
                } else {
                    message.setText(
                            "Invalid username or password.");
                }
            } catch (SQLException ex) {
                message.setText("Login failed.");
                ex.printStackTrace();
            }
        });

        password.setOnAction(e -> loginButton.fire());

        Label accountText = createSubtitle(
                "Don't have an account?");

        Hyperlink registerLink = createLink("Register");
        registerLink.setOnAction(e -> showRegister());

        HBox registerRow = new HBox(
                4, accountText, registerLink);
        registerRow.setAlignment(Pos.CENTER);

        card.getChildren().addAll(
                logo, title, subtitle,
                username, password, loginButton,
                message, registerRow);

        display(card);
    }

    // REGISTER SCREEN
    private void showRegister() {
        VBox card = createCard();

        Label logo = createLogo();
        Label title = createTitle("Create account");
        Label subtitle = createSubtitle(
                "Join Java Quest and start learning");

        TextField username = new TextField();
        username.setPromptText("Enter username");
        styleInput(username);

        TextField email = new TextField();
        email.setPromptText("Enter email");
        styleInput(email);

        PasswordField password = new PasswordField();
        password.setPromptText("Enter password");
        styleInput(password);

        Button registerButton = createButton("Register");
        Label message = createMessage();

        registerButton.setOnAction(e -> {
            String user = username.getText().trim();
            String mail = email.getText().trim();
            String pass = password.getText();

            message.setStyle("-fx-text-fill: #fca5a5;");

            if (user.isEmpty() || mail.isEmpty()
                    || pass.isEmpty()) {
                message.setText("Please fill in all fields.");
                return;
            }

            if (pass.length() < 8) {
                message.setText(
                        "Password must have at least 8 characters.");
                return;
            }

            if (!mail.contains("@")) {
                message.setText("Please enter a valid email.");
                return;
            }

            try {
                if (Database.registerUser(user, mail, pass)) {
                    message.setStyle(
                            "-fx-text-fill: lightgreen;");
                    message.setText("Registration successful!");

                    username.clear();
                    email.clear();
                    password.clear();
                } else {
                    message.setText("Registration failed.");
                }
            } catch (SQLException ex) {
                if (ex.getMessage() != null
                        && ex.getMessage().contains(
                                "UNIQUE constraint failed")) {
                    message.setText("Username already exists.");
                } else {
                    message.setText("Database error.");
                }
                ex.printStackTrace();
            }
        });

        Label accountText = createSubtitle(
                "Already have an account?");

        Hyperlink loginLink = createLink("Login");
        loginLink.setOnAction(e -> showLogin());

        HBox loginRow = new HBox(
                4, accountText, loginLink);
        loginRow.setAlignment(Pos.CENTER);

        card.getChildren().addAll(
                logo, title, subtitle,
                username, email, password,
                registerButton, message, loginRow);

        display(card);
    }

    // DASHBOARD
    private void showDashboard(String username) {
        VBox card = createCard();

        Label logo = createLogo();
        Label title = createTitle("Java Quest");

        Label welcome = createSubtitle(
                "Welcome, " + username + "!");

        Label description = createSubtitle(
                "Your learning journey starts here.");

        Button learnButton = createButton("Learn Java");
        Button quizButton = createButton("Take Quiz");
        Button progressButton = createButton("My Progress");
        Button logoutButton = createButton("Logout");

        learnButton.setOnAction(e -> showLearnJava(username));
        quizButton.setOnAction(e -> showQuiz(username));
        progressButton.setOnAction(e -> showProgress(username));
        logoutButton.setOnAction(e -> showLogin());

        card.getChildren().addAll(
                logo, title, welcome, description,
                learnButton, quizButton,
                progressButton, logoutButton);

        display(card);
    }

    // LEARN JAVA SCREEN
    private void showLearnJava(String username) {
        VBox card = createCard();

        Label logo = createLogo();
        Label title = createTitle("Learn Java");

        Label subtitle = createSubtitle(
                "Select a topic to start learning");

        String[] topics = {
                "1. Introduction to Java",
                "2. Variables and Data Types",
                "3. Operators",
                "4. Conditional Statements",
                "5. Loops",
                "6. Arrays",
                "7. Methods",
                "8. Objects",
                "9. Classes"
        };

        card.getChildren().addAll(logo, title, subtitle);

        for (int i = 0; i < topics.length; i++) {
            final int index = i;

            Button topicButton = createButton(topics[i]);

            topicButton.setOnAction(e ->
                    showLesson(username, topics[index],
                            getLessonContent(index)));

            card.getChildren().add(topicButton);
        }

        Button backButton = createButton("Back to Dashboard");
        backButton.setOnAction(e -> showDashboard(username));

        card.getChildren().add(backButton);

        display(card);
    }

    // DETAILED LEARNING CONTENT
    private String getLessonContent(int index) {

        String[] lessons = {

            // LESSON 1
            "INTRODUCTION\n\n"
            + "Java is a high-level, object-oriented programming "
            + "language developed by James Gosling at Sun "
            + "Microsystems and released in 1995.\n\n"
            + "Java is used to develop desktop applications, "
            + "web applications, Android applications and "
            + "enterprise software.\n\n"

            + "FEATURES OF JAVA\n\n"
            + "1. Platform independent: Java bytecode can run "
            + "on different operating systems with a compatible JVM.\n\n"
            + "2. Object-oriented: Java supports classes and objects.\n\n"
            + "3. Robust: Java provides exception handling and "
            + "automatic memory management.\n\n"
            + "4. Multithreaded: Java supports multiple threads "
            + "of execution.\n\n"

            + "JDK, JRE AND JVM\n\n"
            + "JDK: Java Development Kit contains tools for "
            + "developing Java programs.\n\n"
            + "JRE: Java Runtime Environment provides the "
            + "environment needed to run Java programs.\n\n"
            + "JVM: Java Virtual Machine executes Java bytecode.\n\n"

            + "PROGRAM 1: HELLO WORLD\n\n"
            + "public class Hello {\n"
            + "    public static void main(String[] args) {\n"
            + "        System.out.println(\"Hello World\");\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\nHello World\n\n"

            + "PROGRAM 2: PRINTING A NAME\n\n"
            + "public class Demo {\n"
            + "    public static void main(String[] args) {\n"
            + "        System.out.println(\"Welcome to Java\");\n"
            + "        System.out.println(\"Java Quest\");\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\nWelcome to Java\nJava Quest\n\n"

            + "EXPLANATION\n"
            + "The main method is the traditional entry point "
            + "of a Java application. System.out.println() prints "
            + "a value followed by a new line.\n\n"
            + "PRACTICE\n"
            + "Write a program to print your name, college "
            + "and course.",

            // LESSON 2
            "VARIABLES AND DATA TYPES\n\n"
            + "A variable is a named storage location used "
            + "to hold a value during program execution.\n\n"

            + "SYNTAX\n"
            + "dataType variableName = value;\n\n"

            + "Example:\n"
            + "int age = 20;\n"
            + "double marks = 95.5;\n"
            + "String name = \"Student\";\n\n"

            + "PRIMITIVE DATA TYPES\n\n"
            + "byte: Small integer values.\n"
            + "short: Integer values with a larger range than byte.\n"
            + "int: Commonly used whole numbers.\n"
            + "long: Large whole numbers.\n"
            + "float: Decimal numbers, such as 5.5f.\n"
            + "double: Higher precision decimal numbers.\n"
            + "char: A single UTF-16 character unit.\n"
            + "boolean: true or false.\n\n"

            + "NON-PRIMITIVE TYPES\n\n"
            + "String, arrays and classes are reference types.\n\n"

            + "VARIABLE SCOPE\n\n"
            + "Local variables are declared inside methods "
            + "or blocks.\n"
            + "Instance variables belong to objects.\n"
            + "Static variables belong to a class.\n\n"

            + "PROGRAM 1: DIFFERENT DATA TYPES\n\n"
            + "public class DataTypes {\n"
            + "    public static void main(String[] args) {\n"
            + "        int age = 20;\n"
            + "        double price = 99.50;\n"
            + "        char grade = 'A';\n"
            + "        boolean pass = true;\n"
            + "        String name = \"Ravi\";\n"
            + "        System.out.println(name);\n"
            + "        System.out.println(age);\n"
            + "        System.out.println(price);\n"
            + "        System.out.println(grade);\n"
            + "        System.out.println(pass);\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\nRavi\n20\n99.5\nA\ntrue\n\n"

            + "PROGRAM 2: ADD TWO NUMBERS\n\n"
            + "public class Addition {\n"
            + "    public static void main(String[] args) {\n"
            + "        int a = 10;\n"
            + "        int b = 20;\n"
            + "        int sum = a + b;\n"
            + "        System.out.println(sum);\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\n30\n\n"

            + "TYPE CASTING\n\n"
            + "Type casting converts a value from one type "
            + "to another.\n\n"
            + "Example:\n"
            + "double x = 10;\n"
            + "int y = (int) 9.8;\n\n"
            + "y becomes 9 because the fractional part is lost.\n\n"

            + "PRACTICE\n"
            + "Declare variables for a student's name, age "
            + "and percentage and print them.",

            // LESSON 3
            "OPERATORS\n\n"
            + "Operators are symbols used to perform operations "
            + "on variables and values.\n\n"

            + "1. ARITHMETIC OPERATORS\n\n"
            + "+ Addition\n"
            + "- Subtraction\n"
            + "* Multiplication\n"
            + "/ Division\n"
            + "% Remainder\n\n"

            + "2. RELATIONAL OPERATORS\n\n"
            + "> Greater than\n"
            + "< Less than\n"
            + ">= Greater than or equal to\n"
            + "<= Less than or equal to\n"
            + "== Equal to\n"
            + "!= Not equal to\n\n"

            + "3. LOGICAL OPERATORS\n\n"
            + "&& Logical AND\n"
            + "|| Logical OR\n"
            + "! Logical NOT\n\n"

            + "4. ASSIGNMENT OPERATORS\n\n"
            + "= Assign a value\n"
            + "+= Add and assign\n"
            + "-= Subtract and assign\n"
            + "*= Multiply and assign\n"
            + "/= Divide and assign\n\n"

            + "5. UNARY OPERATORS\n\n"
            + "++ Increment by one\n"
            + "-- Decrement by one\n\n"

            + "PROGRAM 1: ARITHMETIC OPERATORS\n\n"
            + "public class Operators {\n"
            + "    public static void main(String[] args) {\n"
            + "        int a = 10;\n"
            + "        int b = 3;\n"
            + "        System.out.println(a + b);\n"
            + "        System.out.println(a - b);\n"
            + "        System.out.println(a * b);\n"
            + "        System.out.println(a / b);\n"
            + "        System.out.println(a % b);\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\n13\n7\n30\n3\n1\n\n"

            + "Integer division discards the fractional part.\n\n"

            + "PROGRAM 2: LOGICAL OPERATORS\n\n"
            + "public class Logical {\n"
            + "    public static void main(String[] args) {\n"
            + "        int age = 20;\n"
            + "        boolean student = true;\n"
            + "        System.out.println(age >= 18 && student);\n"
            + "        System.out.println(age < 18 || student);\n"
            + "        System.out.println(!student);\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\ntrue\ntrue\nfalse\n\n"

            + "PRACTICE\n"
            + "Write a program to calculate the area of a "
            + "rectangle using multiplication.",

            // LESSON 4
            "CONDITIONAL STATEMENTS\n\n"
            + "Conditional statements allow a program to "
            + "make decisions based on a condition.\n\n"

            + "1. IF STATEMENT\n\n"
            + "Executes a block of code when the condition "
            + "is true.\n\n"
            + "Syntax:\n"
            + "if (condition) {\n"
            + "    // statements\n"
            + "}\n\n"

            + "2. IF-ELSE STATEMENT\n\n"
            + "Executes one block when the condition is true "
            + "and another when it is false.\n\n"

            + "3. ELSE-IF LADDER\n\n"
            + "Checks multiple conditions in order.\n\n"

            + "4. SWITCH STATEMENT\n\n"
            + "Selects a matching case based on a value. "
            + "A break statement can prevent fall-through "
            + "in traditional switch statements.\n\n"

            + "PROGRAM 1: EVEN OR ODD\n\n"
            + "public class EvenOdd {\n"
            + "    public static void main(String[] args) {\n"
            + "        int n = 12;\n"
            + "        if (n % 2 == 0) {\n"
            + "            System.out.println(\"Even\");\n"
            + "        } else {\n"
            + "            System.out.println(\"Odd\");\n"
            + "        }\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\nEven\n\n"

            + "PROGRAM 2: STUDENT GRADE\n\n"
            + "public class Grade {\n"
            + "    public static void main(String[] args) {\n"
            + "        int marks = 85;\n"
            + "        if (marks >= 90) {\n"
            + "            System.out.println(\"Grade A\");\n"
            + "        } else if (marks >= 75) {\n"
            + "            System.out.println(\"Grade B\");\n"
            + "        } else if (marks >= 40) {\n"
            + "            System.out.println(\"Pass\");\n"
            + "        } else {\n"
            + "            System.out.println(\"Fail\");\n"
            + "        }\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\nGrade B\n\n"

            + "PROGRAM 3: SWITCH\n\n"
            + "public class Day {\n"
            + "    public static void main(String[] args) {\n"
            + "        int day = 2;\n"
            + "        switch (day) {\n"
            + "            case 1:\n"
            + "                System.out.println(\"Monday\");\n"
            + "                break;\n"
            + "            case 2:\n"
            + "                System.out.println(\"Tuesday\");\n"
            + "                break;\n"
            + "            default:\n"
            + "                System.out.println(\"Other day\");\n"
            + "        }\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\nTuesday\n\n"

            + "PRACTICE\n"
            + "Write a program to find the largest of "
            + "three numbers.",

            // LESSON 5
            "LOOPS\n\n"
            + "A loop repeatedly executes a block of code "
            + "while a condition is satisfied.\n\n"

            + "1. FOR LOOP\n\n"
            + "Useful when the number of repetitions is known.\n\n"
            + "Syntax:\n"
            + "for (initialization; condition; update) {\n"
            + "    // statements\n"
            + "}\n\n"

            + "2. WHILE LOOP\n\n"
            + "Checks the condition before executing "
            + "the loop body.\n\n"
            + "Syntax:\n"
            + "while (condition) {\n"
            + "    // statements\n"
            + "}\n\n"

            + "3. DO-WHILE LOOP\n\n"
            + "Checks the condition after executing the "
            + "loop body. It executes at least once.\n\n"
            + "Syntax:\n"
            + "do {\n"
            + "    // statements\n"
            + "} while (condition);\n\n"

            + "4. BREAK AND CONTINUE\n\n"
            + "break terminates the nearest loop.\n"
            + "continue skips the remaining statements "
            + "in the current iteration.\n\n"

            + "PROGRAM 1: PRINT 1 TO 5\n\n"
            + "public class ForLoop {\n"
            + "    public static void main(String[] args) {\n"
            + "        for (int i = 1; i <= 5; i++) {\n"
            + "            System.out.println(i);\n"
            + "        }\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\n1\n2\n3\n4\n5\n\n"

            + "PROGRAM 2: FACTORIAL\n\n"
            + "public class Factorial {\n"
            + "    public static void main(String[] args) {\n"
            + "        int n = 5;\n"
            + "        int fact = 1;\n"
            + "        for (int i = 1; i <= n; i++) {\n"
            + "            fact = fact * i;\n"
            + "        }\n"
            + "        System.out.println(fact);\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\n120\n\n"

            + "PROGRAM 3: WHILE LOOP\n\n"
            + "public class WhileLoop {\n"
            + "    public static void main(String[] args) {\n"
            + "        int i = 1;\n"
            + "        while (i <= 3) {\n"
            + "            System.out.println(i);\n"
            + "            i++;\n"
            + "        }\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\n1\n2\n3\n\n"

            + "PRACTICE\n"
            + "Write a program to print the multiplication "
            + "table of 5.",

            // LESSON 6
            "ARRAYS\n\n"
            + "An array is a fixed-size collection of "
            + "elements of the same declared type.\n\n"
            + "Each element is accessed using an index. "
            + "The first index is 0.\n\n"

            + "DECLARATION\n\n"
            + "int[] marks = new int[3];\n"
            + "marks[0] = 80;\n"
            + "marks[1] = 90;\n"
            + "marks[2] = 95;\n\n"

            + "INITIALIZATION\n\n"
            + "int[] numbers = {10, 20, 30};\n\n"

            + "TYPES OF ARRAYS\n\n"
            + "1. One-dimensional array: A single sequence "
            + "of elements.\n\n"
            + "2. Two-dimensional array: An array of arrays, "
            + "often used to represent rows and columns.\n\n"

            + "ARRAY LENGTH\n\n"
            + "numbers.length returns the number of elements.\n\n"

            + "PROGRAM 1: PRINT ARRAY ELEMENTS\n\n"
            + "public class ArrayDemo {\n"
            + "    public static void main(String[] args) {\n"
            + "        int[] a = {10, 20, 30};\n"
            + "        for (int i = 0; i < a.length; i++) {\n"
            + "            System.out.println(a[i]);\n"
            + "        }\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\n10\n20\n30\n\n"

            + "PROGRAM 2: SUM OF ARRAY ELEMENTS\n\n"
            + "public class ArraySum {\n"
            + "    public static void main(String[] args) {\n"
            + "        int[] a = {10, 20, 30, 40};\n"
            + "        int sum = 0;\n"
            + "        for (int n : a) {\n"
            + "            sum += n;\n"
            + "        }\n"
            + "        System.out.println(\"Sum: \" + sum);\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\nSum: 100\n\n"

            + "PROGRAM 3: TWO-DIMENSIONAL ARRAY\n\n"
            + "public class Matrix {\n"
            + "    public static void main(String[] args) {\n"
            + "        int[][] a = {{1, 2}, {3, 4}};\n"
            + "        for (int i = 0; i < a.length; i++) {\n"
            + "            for (int j = 0; j < a[i].length; j++) {\n"
            + "                System.out.print(a[i][j] + \" \");\n"
            + "            }\n"
            + "            System.out.println();\n"
            + "        }\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\n1 2\n3 4\n\n"

            + "PRACTICE\n"
            + "Write a program to find the largest "
            + "element in an array.",

            // LESSON 7
            "METHODS\n\n"
            + "A method is a named block of code that "
            + "performs a particular task.\n\n"
            + "Methods help divide large programs into "
            + "smaller, reusable parts.\n\n"

            + "ADVANTAGES\n\n"
            + "1. Reduces code repetition.\n"
            + "2. Improves readability.\n"
            + "3. Makes testing easier.\n"
            + "4. Supports code reuse.\n\n"

            + "METHOD SYNTAX\n\n"
            + "returnType methodName(parameters) {\n"
            + "    // method body\n"
            + "    return value;\n"
            + "}\n\n"

            + "METHOD COMPONENTS\n\n"
            + "Return type: Type of value returned.\n"
            + "Method name: Name used to call the method.\n"
            + "Parameters: Variables that receive input.\n"
            + "Method body: Statements executed by the method.\n\n"

            + "TYPES OF METHODS\n\n"
            + "1. Static methods belong to a class.\n"
            + "2. Instance methods operate on an object.\n"
            + "3. Void methods do not return a value.\n"
            + "4. Value-returning methods return a result.\n\n"

            + "PROGRAM 1: ADD TWO NUMBERS\n\n"
            + "public class MethodDemo {\n"
            + "    static int add(int a, int b) {\n"
            + "        return a + b;\n"
            + "    }\n\n"
            + "    public static void main(String[] args) {\n"
            + "        int result = add(10, 5);\n"
            + "        System.out.println(result);\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\n15\n\n"

            + "EXPLANATION\n"
            + "The add method receives two integer parameters "
            + "and returns their sum.\n\n"

            + "PROGRAM 2: VOID METHOD\n\n"
            + "public class Greeting {\n"
            + "    static void greet() {\n"
            + "        System.out.println(\"Welcome to Java\");\n"
            + "    }\n\n"
            + "    public static void main(String[] args) {\n"
            + "        greet();\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\nWelcome to Java\n\n"

            + "METHOD OVERLOADING\n\n"
            + "Method overloading means defining methods "
            + "with the same name but different parameter "
            + "lists in a class.\n\n"

            + "PROGRAM 3: METHOD OVERLOADING\n\n"
            + "public class Overloading {\n"
            + "    static int add(int a, int b) {\n"
            + "        return a + b;\n"
            + "    }\n\n"
            + "    static int add(int a, int b, int c) {\n"
            + "        return a + b + c;\n"
            + "    }\n\n"
            + "    public static void main(String[] args) {\n"
            + "        System.out.println(add(5, 10));\n"
            + "        System.out.println(add(5, 10, 15));\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\n15\n30\n\n"

            + "PRACTICE\n"
            + "Create a method that accepts a number "
            + "and returns its square.",

            // LESSON 8
            "OBJECTS\n\n"
            + "An object is an instance of a class. "
            + "It represents an entity that has state "
            + "and behaviour.\n\n"

            + "For example, a car can have a color, "
            + "model and speed. It can also perform "
            + "actions such as starting and stopping.\n\n"

            + "CHARACTERISTICS OF AN OBJECT\n\n"
            + "1. State: Data stored in fields.\n"
            + "2. Behaviour: Actions performed by methods.\n"
            + "3. Identity: Distinguishes one object "
            + "from another.\n\n"

            + "OBJECT CREATION\n\n"
            + "Syntax:\n"
            + "ClassName reference = new ClassName();\n\n"
            + "Example:\n"
            + "Student s = new Student();\n\n"

            + "The new keyword creates an object and "
            + "calls a constructor.\n\n"

            + "ACCESSING OBJECT MEMBERS\n\n"
            + "Use the dot operator to access fields "
            + "and methods through an object reference.\n\n"
            + "Example:\n"
            + "s.name = \"Ravi\";\n"
            + "s.display();\n\n"

            + "PROGRAM 1: CREATE A STUDENT OBJECT\n\n"
            + "class Student {\n"
            + "    String name;\n"
            + "    int age;\n\n"
            + "    void display() {\n"
            + "        System.out.println(name);\n"
            + "        System.out.println(age);\n"
            + "    }\n"
            + "}\n\n"
            + "public class ObjectDemo {\n"
            + "    public static void main(String[] args) {\n"
            + "        Student s = new Student();\n"
            + "        s.name = \"Ravi\";\n"
            + "        s.age = 20;\n"
            + "        s.display();\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\nRavi\n20\n\n"

            + "MULTIPLE OBJECTS\n\n"
            + "A class can be used to create multiple "
            + "objects. Each object can have its own "
            + "instance variable values.\n\n"

            + "PROGRAM 2: TWO OBJECTS\n\n"
            + "class Car {\n"
            + "    String color;\n"
            + "}\n\n"
            + "public class CarDemo {\n"
            + "    public static void main(String[] args) {\n"
            + "        Car c1 = new Car();\n"
            + "        Car c2 = new Car();\n"
            + "        c1.color = \"Red\";\n"
            + "        c2.color = \"Blue\";\n"
            + "        System.out.println(c1.color);\n"
            + "        System.out.println(c2.color);\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\nRed\nBlue\n\n"

            + "OBJECT REFERENCES\n\n"
            + "A reference variable holds a reference "
            + "to an object. Two reference variables "
            + "can refer to the same object.\n\n"

            + "Example:\n"
            + "Car c3 = c1;\n\n"
            + "Changing c3.color also changes the field "
            + "seen through c1 because both refer "
            + "to the same object.\n\n"

            + "PRACTICE\n"
            + "Create a Book class and create two "
            + "objects with different titles.",

            // LESSON 9
            "CLASSES\n\n"
            + "A class is a blueprint or template used "
            + "to create objects. It defines the data "
            + "and behaviour of its objects.\n\n"

            + "A class can contain:\n\n"
            + "1. Fields or variables.\n"
            + "2. Methods.\n"
            + "3. Constructors.\n"
            + "4. Access modifiers.\n\n"

            + "CLASS SYNTAX\n\n"
            + "class ClassName {\n"
            + "    // fields\n"
            + "    // constructors\n"
            + "    // methods\n"
            + "}\n\n"

            + "CONSTRUCTORS\n\n"
            + "A constructor initializes a new object. "
            + "It has the same name as the class "
            + "and has no return type.\n\n"

            + "Example:\n"
            + "Student(String name) {\n"
            + "    this.name = name;\n"
            + "}\n\n"

            + "The this keyword refers to the current "
            + "object.\n\n"

            + "ACCESS MODIFIERS\n\n"
            + "public: Accessible wherever the class "
            + "and member are accessible.\n\n"
            + "private: Accessible within the declaring "
            + "class and its nested classes.\n\n"
            + "protected: Accessible in the same package "
            + "and by subclasses under Java's access rules.\n\n"
            + "Default: Accessible within the same package.\n\n"

            + "PROGRAM 1: CLASS AND METHOD\n\n"
            + "class Rectangle {\n"
            + "    int length = 10;\n"
            + "    int width = 5;\n\n"
            + "    int area() {\n"
            + "        return length * width;\n"
            + "    }\n"
            + "}\n\n"
            + "public class RectangleDemo {\n"
            + "    public static void main(String[] args) {\n"
            + "        Rectangle r = new Rectangle();\n"
            + "        System.out.println(r.area());\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\n50\n\n"

            + "PROGRAM 2: CONSTRUCTOR\n\n"
            + "class Employee {\n"
            + "    String name;\n"
            + "    int salary;\n\n"
            + "    Employee(String name, int salary) {\n"
            + "        this.name = name;\n"
            + "        this.salary = salary;\n"
            + "    }\n\n"
            + "    void display() {\n"
            + "        System.out.println(name);\n"
            + "        System.out.println(salary);\n"
            + "    }\n"
            + "}\n\n"
            + "public class EmployeeDemo {\n"
            + "    public static void main(String[] args) {\n"
            + "        Employee e = new Employee(\"Ravi\", 25000);\n"
            + "        e.display();\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\nRavi\n25000\n\n"

            + "ENCAPSULATION\n\n"
            + "Encapsulation combines data and methods "
            + "inside a class and controls access to "
            + "the data using access modifiers.\n\n"

            + "PROGRAM 3: PRIVATE FIELD AND GETTER\n\n"
            + "class Account {\n"
            + "    private int balance = 1000;\n\n"
            + "    int getBalance() {\n"
            + "        return balance;\n"
            + "    }\n"
            + "}\n\n"
            + "public class AccountDemo {\n"
            + "    public static void main(String[] args) {\n"
            + "        Account a = new Account();\n"
            + "        System.out.println(a.getBalance());\n"
            + "    }\n"
            + "}\n\n"
            + "OUTPUT\n1000\n\n"

            + "CLASS VS OBJECT\n\n"
            + "A class is a blueprint.\n"
            + "An object is an instance of that blueprint.\n"
            + "One class can create many objects.\n\n"

            + "PRACTICE\n"
            + "Create a Circle class with a radius "
            + "and a method to calculate its area."
        };

        return lessons[index];
    }

    // INDIVIDUAL LESSON SCREEN - UPDATED
    private void showLesson(String username,
                            String topic, String lesson) {

        VBox card = createCard();

        // Make the learning board wider
        card.setMaxWidth(700);
        card.setPrefWidth(700);

        Label logo = createLogo();
        Label title = createTitle("Java Lesson");

        Label topicLabel = createSubtitle(topic);
        topicLabel.setWrapText(true);

        topicLabel.setStyle(
                "-fx-font-size: 17px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: #a5b4fc;");

        // Read-only scrollable learning board
        TextArea content = new TextArea();

        content.setText(lesson);
        content.setEditable(false);
        content.setWrapText(true);
        content.setFocusTraversable(false);

        content.setPrefHeight(380);
        content.setMinHeight(250);
        content.setMaxWidth(Double.MAX_VALUE);

        content.setStyle(
                "-fx-control-inner-background: #11182c;"
                + "-fx-background-color: #11182c;"
                + "-fx-text-fill: white;"
                + "-fx-font-family: 'Consolas';"
                + "-fx-font-size: 15px;"
                + "-fx-border-color: #414963;"
                + "-fx-border-radius: 10;"
                + "-fx-background-radius: 10;"
                + "-fx-highlight-fill: #6366f1;"
                + "-fx-highlight-text-fill: white;"
                + "-fx-padding: 10;");

        // Start every lesson from the top
        content.positionCaret(0);
        content.setScrollTop(0);

        Button backButton = createButton("Back to Topics");
        backButton.setOnAction(e -> showLearnJava(username));

        card.getChildren().addAll(
                logo, title, topicLabel, content, backButton);

        display(card);
    }

    // QUIZ SCREEN
    private void showQuiz(String username) {
        VBox card = createCard();

        Label logo = createLogo();
        Label title = createTitle("Java Quiz");

        String[] questions = {
                "Which keyword is used to inherit a class in Java?",
                "Which method is the traditional entry point of a Java program?",
                "Which data type is commonly used for whole numbers?",
                "Which symbol is used for addition?",
                "Which statement is used for decision making?",
                "Which loop executes at least once?",
                "What is the first index of an array?",
                "Which keyword is used to create an object?",
                "Which keyword is used to define a class?",
                "Which operator checks equality of primitive values?",
                "Which keyword exits a loop?",
                "What is a method in Java?",
                "What is an object in Java?",
                "What is a class in Java?"
        };

        String[][] options = {
                {"implements", "extends", "import"},
                {"start()", "main()", "run()"},
                {"int", "double", "boolean"},
                {"+", "-", "*"},
                {"if", "for", "break"},
                {"while", "for", "do-while"},
                {"1", "0", "-1"},
                {"new", "class", "void"},
                {"class", "int", "return"},
                {"=", "==", "!="},
                {"continue", "break", "static"},
                {"A block of code", "A data type", "An operator"},
                {"A loop", "An instance of a class", "A variable"},
                {"A loop", "An operator", "A blueprint for objects"}
        };

        // 0 = A, 1 = B, 2 = C
        int[] correctAnswers = {
                1, 1, 0, 0, 0, 2, 1,
                0, 0, 1, 1, 0, 1, 2
        };

        int[] userAnswers = new int[questions.length];
        int[] current = {0};
        int[] score = {0};

        Label progress = createSubtitle(
                "Question 1 of " + questions.length);

        Label question = createSubtitle(
                "1. " + questions[0]);

        question.setWrapText(true);
        question.setMaxWidth(320);

        question.setStyle(
                "-fx-font-size: 16px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: white;");

        ToggleGroup group = new ToggleGroup();

        RadioButton a = new RadioButton(
                "A. " + options[0][0]);

        RadioButton b = new RadioButton(
                "B. " + options[0][1]);

        RadioButton c = new RadioButton(
                "C. " + options[0][2]);

        a.setToggleGroup(group);
        b.setToggleGroup(group);
        c.setToggleGroup(group);

        a.setStyle("-fx-text-fill: white;");
        b.setStyle("-fx-text-fill: white;");
        c.setStyle("-fx-text-fill: white;");

        a.setWrapText(true);
        b.setWrapText(true);
        c.setWrapText(true);

        Label result = createMessage();

        Button submit = createButton("Submit Answer");
        Button back = createButton("Back to Dashboard");

        submit.setOnAction(e -> {

            if (group.getSelectedToggle() == null) {
                result.setText("Select an answer first.");
                return;
            }

            int selected;

            if (a.isSelected()) {
                selected = 0;
            } else if (b.isSelected()) {
                selected = 1;
            } else {
                selected = 2;
            }

            userAnswers[current[0]] = selected;

            if (selected == correctAnswers[current[0]]) {
                score[0]++;
            }

            current[0]++;

            if (current[0] < questions.length) {

                int i = current[0];

                progress.setText(
                        "Question " + (i + 1)
                        + " of " + questions.length);

                question.setText(
                        (i + 1) + ". " + questions[i]);

                a.setText("A. " + options[i][0]);
                b.setText("B. " + options[i][1]);
                c.setText("C. " + options[i][2]);

                group.selectToggle(null);
                result.setText("");

                if (i == questions.length - 1) {
                    submit.setText("Finish Quiz");
                }

            } else {

                String finalScore = score[0] + "/"
                        + questions.length;

                boolean saved = true;

                try {
                    Database.saveScore(username, finalScore);
                } catch (SQLException ex) {
                    saved = false;
                    ex.printStackTrace();
                }

                showAnswerPaper(
                        username, questions, options,
                        correctAnswers, userAnswers,
                        score[0], saved);
            }
        });

        back.setOnAction(e -> showDashboard(username));

        card.getChildren().addAll(
                logo, title, progress, question,
                a, b, c, submit, result, back);

        display(card);
    }

    // ANSWER PAPER SCREEN
    private void showAnswerPaper(
            String username,
            String[] questions,
            String[][] options,
            int[] correctAnswers,
            int[] userAnswers,
            int score,
            boolean saved) {

        VBox card = createCard();

        Label logo = createLogo();
        Label title = createTitle("Answer Paper");

        Label student = createSubtitle(
                "Student: " + username);

        Label totalScore = createSubtitle(
                "Final Score: " + score + "/"
                + questions.length);

        totalScore.setStyle(
                "-fx-font-size: 20px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: lightgreen;");

        int wrong = questions.length - score;

        Label correctCount = createSubtitle(
                "Correct Answers: " + score);

        correctCount.setStyle(
                "-fx-text-fill: lightgreen;");

        Label wrongCount = createSubtitle(
                "Wrong Answers: " + wrong);

        wrongCount.setStyle(
                "-fx-text-fill: #fca5a5;");

        double percentage = score * 100.0 / questions.length;

        Label percentageLabel = createSubtitle(
                String.format("Percentage: %.2f%%", percentage));

        card.getChildren().addAll(
                logo, title, student, totalScore,
                correctCount, wrongCount, percentageLabel);

        if (!saved) {
            Label warning = createMessage();
            warning.setText("Score could not be saved.");
            card.getChildren().add(warning);
        }

        String[] letters = {"A", "B", "C"};

        for (int i = 0; i < questions.length; i++) {

            VBox answerCard = new VBox(8);
            answerCard.setMaxWidth(320);

            answerCard.setStyle(
                    "-fx-background-color: #11182c;"
                    + "-fx-background-radius: 12;"
                    + "-fx-padding: 15;");

            Label question = createSubtitle(
                    (i + 1) + ". " + questions[i]);

            question.setWrapText(true);

            question.setStyle(
                    "-fx-font-size: 15px;"
                    + "-fx-font-weight: bold;"
                    + "-fx-text-fill: white;");

            boolean isCorrect =
                    userAnswers[i] == correctAnswers[i];

            String selectedAnswer =
                    letters[userAnswers[i]] + ". "
                    + options[i][userAnswers[i]];

            String correctAnswer =
                    letters[correctAnswers[i]] + ". "
                    + options[i][correctAnswers[i]];

            Label userAnswer = createSubtitle(
                    "Your answer: " + selectedAnswer);

            userAnswer.setWrapText(true);

            Label correct = createSubtitle(
                    "Correct answer: " + correctAnswer);

            correct.setWrapText(true);

            correct.setStyle(
                    "-fx-text-fill: lightgreen;"
                    + "-fx-font-size: 14px;");

            Label status;

            if (isCorrect) {

                status = createSubtitle("Correct");

                status.setStyle(
                        "-fx-text-fill: lightgreen;"
                        + "-fx-font-weight: bold;");

                userAnswer.setStyle(
                        "-fx-text-fill: lightgreen;");

            } else {

                status = createSubtitle("Wrong");

                status.setStyle(
                        "-fx-text-fill: #fca5a5;"
                        + "-fx-font-weight: bold;");

                userAnswer.setStyle(
                        "-fx-text-fill: #fca5a5;");
            }

            answerCard.getChildren().addAll(
                    question, userAnswer, correct, status);

            card.getChildren().add(answerCard);
        }

        Button retry = createButton("Retry Quiz");
        retry.setOnAction(e -> showQuiz(username));

        Button back = createButton("Back to Dashboard");
        back.setOnAction(e -> showDashboard(username));

        card.getChildren().addAll(retry, back);

        display(card);
    }

    // PROGRESS SCREEN
    private void showProgress(String username) {
        VBox card = createCard();

        Label logo = createLogo();
        Label title = createTitle("My Progress");

        Label welcome = createSubtitle(
                "Student: " + username);

        String savedScore = "No quiz attempted yet.";

        try {
            savedScore = Database.getScore(username);

            if (savedScore == null || savedScore.equals("0")) {
                savedScore = "No quiz attempted yet.";
            }

        } catch (SQLException ex) {
            savedScore = "Could not load score.";
            ex.printStackTrace();
        }

        Label score = createSubtitle(
                "Last quiz score: " + savedScore);

        score.setWrapText(true);

        score.setStyle(
                "-fx-font-size: 18px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: lightgreen;");

        Button back = createButton("Back to Dashboard");
        back.setOnAction(e -> showDashboard(username));

        card.getChildren().addAll(
                logo, title, welcome, score, back);

        display(card);
    }

    // DISPLAY SCREEN - UPDATED
    private void display(VBox card) {

        StackPane centerPane = new StackPane(card);
        centerPane.setAlignment(Pos.CENTER);
        centerPane.setPadding(new Insets(20));

        ScrollPane scroll = new ScrollPane(centerPane);

        scroll.setFitToWidth(true);

        // Allow long screens to scroll
        scroll.setFitToHeight(false);

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER);

        scroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED);

        scroll.setStyle(
                "-fx-background: transparent;"
                + "-fx-background-color: transparent;"
                + "-fx-border-color: transparent;");

        StackPane root = new StackPane(scroll);

        root.setStyle(
                "-fx-background-color: linear-gradient("
                + "to bottom right, #0f172a, #241342, #111827);");

        stage.setScene(new Scene(root, 800, 600));
    }

    // CARD DESIGN
    private VBox createCard() {
        VBox card = new VBox(12);
        card.setAlignment(Pos.CENTER);
        card.setMaxWidth(400);
        card.setMaxHeight(Region.USE_PREF_SIZE);

        card.setStyle(
                "-fx-background-color: #1e243b;"
                + "-fx-background-radius: 24;"
                + "-fx-border-color: #45415e;"
                + "-fx-border-radius: 24;"
                + "-fx-padding: 28;"
                + "-fx-effect: dropshadow(gaussian, "
                + "#080b18, 20, 0.2, 0, 6);");

        return card;
    }

    // LOGO
    private Label createLogo() {
        Label logo = new Label("JAVA QUEST");

        logo.setStyle(
                "-fx-font-size: 15px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: #a5b4fc;"
                + "-fx-background-color: #303451;"
                + "-fx-background-radius: 20;"
                + "-fx-padding: 7 16;");

        return logo;
    }

    // TITLE
    private Label createTitle(String text) {
        Label label = new Label(text);

        label.setStyle(
                "-fx-font-size: 30px;"
                + "-fx-font-weight: bold;"
                + "-fx-text-fill: white;");

        return label;
    }

    // SUBTITLE
    private Label createSubtitle(String text) {
        Label label = new Label(text);

        label.setStyle(
                "-fx-font-size: 13px;"
                + "-fx-text-fill: #b8c1d8;");

        return label;
    }

    // INPUT DESIGN
    private void styleInput(TextField field) {
        field.setPrefHeight(42);
        field.setMaxWidth(300);

        field.setStyle(
                "-fx-background-color: #11182c;"
                + "-fx-background-radius: 9;"
                + "-fx-border-color: #414963;"
                + "-fx-border-radius: 9;"
                + "-fx-text-fill: white;"
                + "-fx-prompt-text-fill: #94a3b8;"
                + "-fx-font-size: 14px;"
                + "-fx-padding: 10;");
    }

    // BUTTON DESIGN
    private Button createButton(String text) {
        Button button = new Button(text);
        button.setPrefWidth(300);
        button.setPrefHeight(42);

        String normal =
                "-fx-background-color: #6366f1;"
                + "-fx-background-radius: 9;"
                + "-fx-text-fill: white;"
                + "-fx-font-size: 15px;"
                + "-fx-font-weight: bold;"
                + "-fx-cursor: hand;";

        String hover =
                "-fx-background-color: #818cf8;"
                + "-fx-background-radius: 9;"
                + "-fx-text-fill: white;"
                + "-fx-font-size: 15px;"
                + "-fx-font-weight: bold;"
                + "-fx-cursor: hand;";

        button.setStyle(normal);

        button.setOnMouseEntered(e -> button.setStyle(hover));
        button.setOnMouseExited(e -> button.setStyle(normal));

        return button;
    }

    // LINK DESIGN
    private Hyperlink createLink(String text) {
        Hyperlink link = new Hyperlink(text);

        link.setStyle(
                "-fx-text-fill: #a5b4fc;"
                + "-fx-font-size: 13px;"
                + "-fx-font-weight: bold;"
                + "-fx-underline: false;"
                + "-fx-padding: 0;");

        return link;
    }

    // MESSAGE DESIGN
    private Label createMessage() {
        Label label = new Label();
        label.setWrapText(true);
        label.setMaxWidth(300);
        label.setAlignment(Pos.CENTER);

        label.setStyle(
                "-fx-text-fill: #fca5a5;"
                + "-fx-font-size: 12px;");

        return label;
    }

    public static void main(String[] args) {
        launch(args);
    }
}