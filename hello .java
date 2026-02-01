public class hello {
    public static void main(String[] args) {
        // Print Hello World
        System.out.println("Hello, World!");
        
        // Variables and data types
        int age = 25;
        double height = 5.9;
        String name = "John";
        boolean isStudent = true;
        
        // Print variables
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height);
        System.out.println("Is Student: " + isStudent);
        
        // Arithmetic operations
        int sum = 10 + 5;
        int difference = 10 - 5;
        int product = 10 * 5;
        int quotient = 10 / 5;
        
        System.out.println("\nArithmetic Operations:");
        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + difference);
        System.out.println("Product: " + product);
        System.out.println("Quotient: " + quotient);
        
        // If-else statement
        if (age >= 18) {
            System.out.println("\nYou are an adult");
        } else {
            System.out.println("\nYou are a minor");
        }
        
        // For loop
        System.out.println("\nFor loop (1 to 5):");
        for (int i = 1; i <= 5; i++) {
            System.out.println("Count: " + i);
        }
        
        // Array
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println("\nArray elements:");
        for (int num : numbers) {
            System.out.println(num);
        }
    }
}