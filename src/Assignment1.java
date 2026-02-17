import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
// Name: Julio Villarreal
// Class: CS-303 
// Assignment 1
// 2/16/2026


public class Assignment1 {
    // Main method
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        // Given input file for this assignment
        String fileName = "A1input.txt";

        int[] data;
        try { // Try block to assure successfully read on input file
            data = readFileIntoArray(fileName);
        } catch (FileNotFoundException e) {
            System.out.println("ERROR: Could not find input file: " + fileName);
            console.close();
            return;
        }

        boolean running = true;
        while (running) { // while loop used to keep the program running until user decides to exit
            printMenu();
            System.out.print("Choose an option: ");
            String choice = console.nextLine().trim(); // gets user input for menu options

            switch (choice) { 
                case "1": // user trying to find the index of a target integer in the array
                    System.out.print("Enter an integer to search for: ");
                    Integer target = tryParseInt(console.nextLine());
                    if (target == null) {
                        System.out.println("Invalid integer input.");
                        break;
                    }
                    int index = findIndex(data, target);
                    if (index == -1) System.out.println(target + " was NOT found in the array.");
                    else System.out.println(target + " found at index: " + index);
                    break;

                case "2": // user trying to modify an element at a specific index
                    try {
                        System.out.print("Enter index to modify: ");
                        int idx = Integer.parseInt(console.nextLine().trim());

                        System.out.print("Enter new value: ");
                        int newVal = Integer.parseInt(console.nextLine().trim());

                        int[] result = modifyAtIndex(data, idx, newVal);
                        int oldVal = result[0];
                        int updatedVal = result[1];

                        System.out.println("Modified index " + idx + ": old value = " + oldVal + ", new value = " + updatedVal);
                    } catch (NumberFormatException e) {
                        System.out.println("ERROR: You must enter valid integers for index and value .");
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("ERROR: " + e.getMessage());
                    }
                    break;

                case "3": // user trying to add an element to the end of the array
                    try {
                        System.out.print("Enter integer to add to end: ");
                        int valueToAdd = Integer.parseInt(console.nextLine().trim());
                        data = addToEnd(data, valueToAdd);
                        System.out.println("Added " + valueToAdd + " to the end. New length = " + data.length);
                    } catch (NumberFormatException e) {
                        System.out.println("ERROR: You must enter a valid integer.");
                    }
                    break;

                case "4": // for user to remove element at specific index
                    System.out.print("Enter index to remove: ");
                    Integer removeIdx = tryParseInt(console.nextLine());
                    if (removeIdx == null) {
                        System.out.println("Invalid integer input.");
                        break;
                    }
                    try {
                        int removedValue = data[removeIdx];
                        data = removeAtIndex(data, removeIdx);
                        System.out.println("Removed value " + removedValue + " at index " + removeIdx + ". New length = " + data.length);
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("ERROR: " + e.getMessage());
                    }
                    break;

                case "0": // user has decided to quit the program
                    running = false;
                    System.out.println("Goodbye.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

            System.out.println();
        }

        console.close();
    }

    // Methods from Q1

    // Reads all integers from a file into a standard int[] array.
    // first takes count of integers in input file
    // once size is determined, it reads the integers into the array
    public static int[] readFileIntoArray(String fileName) throws FileNotFoundException {
        File file = new File(fileName);

        // count integers to determine array size
        Scanner counter = new Scanner(file);
        int count = 0;
        while (counter.hasNext()) {
            if (counter.hasNextInt()) {
                counter.nextInt();
                count++;
            } else {
                counter.next(); // skips non integers
            }
        }
        counter.close();

        // load integers into the array
        int[] arr = new int[count];
        Scanner reader = new Scanner(file);
        int i = 0;
        while (reader.hasNext() && i < count) {
            if (reader.hasNextInt()) {
                arr[i++] = reader.nextInt();
            } else {
                reader.next();
            }
        }
        reader.close();
        return arr;
    }

    // method to return target index if it exists
    public static int findIndex(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    // method to modify value at index, returns old and new value in an array
    public static int[] modifyAtIndex(int[] arr, int index, int newValue) {
        if (index < 0 || index >= arr.length) {
            throw new IndexOutOfBoundsException("Index " + index + " is out of bounds for length " + arr.length);
        }
        int oldValue = arr[index];
        arr[index] = newValue;
        return new int[] { oldValue, arr[index] };
    }

    // method to add a new integer to the end
    public static int[] addToEnd(int[] arr, int value) {
        int[] newArr = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) newArr[i] = arr[i];
        newArr[arr.length] = value;
        return newArr;
    }

    // method to remove integer at index
    public static int[] removeAtIndex(int[] arr, int index) {
        if (index < 0 || index >= arr.length) {
            throw new IndexOutOfBoundsException("Index " + index + " is out of bounds for length " + arr.length);
        }
        int[] newArr = new int[arr.length - 1];
        int j = 0;
        for (int i = 0; i < arr.length; i++) {
            if (i == index) continue;
            newArr[j++] = arr[i];
        }
        return newArr;
    }

    // Helper methods
    // Method used to print the menu options
    public static void printMenu() {
        System.out.println("Array Interaction Menu");
        System.out.println("1 - Search for an integer");
        System.out.println("2 - Modify value at index");
        System.out.println("3 - Add integer to end");
        System.out.println("4 - Remove integer at index");
        
        System.out.println("0 - Exit");
    }

    public static Integer tryParseInt(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
