package ex_01_Java_Basic;

public class ArrayExample {

    public static void main(String[] args) {

        // 1. Array Declaration and Initialization
        // Method 1: Declare and then initialize
        int[] numbers;
        numbers = new int[5]; // An array of 5 integers, default values are 0

        // Method 2: Declare and initialize on the same line
        String[] fruits = new String[3];

        // 2. Assigning values to array elements
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;
        numbers[3] = 40;
        numbers[4] = 50;

        fruits[0] = "Apple";
        fruits[1] = "Banana";
        fruits[2] = "Cherry";

        // 3. Array Traversal (Iterating through the array)
        System.out.println("--- Iterating through the 'numbers' array using a for loop ---");
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Element at index " + i + ": " + numbers[i]);
        }

        System.out.println("\n--- Iterating through the 'fruits' array using a for-each loop ---");
        for (String fruit : fruits) {
            System.out.println("Fruit: " + fruit);
        }

        // 4. One-step Declaration, Initialization, and Assignment
        double[] temperatures = {25.5, 27.0, 26.8, 28.1};
        System.out.println("\n--- Temperatures array elements ---");
        for (double temp : temperatures) {
            System.out.println(temp);
        }

        // 5. Accessing and Modifying a specific element
        System.out.println("\n--- Accessing and Modifying an element ---");
        System.out.println("The second temperature before modification is: " + temperatures[1]);
        temperatures[1] = 27.5; // Modifying the element at index 1
        System.out.println("The second temperature after modification is: " + temperatures[1]);

        // 6. Getting the size of the array
        System.out.println("\n--- Getting array length ---");
        System.out.println("The number of elements in the 'temperatures' array is: " + temperatures.length);
    }
}