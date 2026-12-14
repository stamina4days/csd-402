import java.util.Arrays;

/**
 * Author: Prince Hubbard
 * Course: CSD402 Java for Programmers
 * Assignment: Module 5.2 - Multi-Dimensional Arrays
 * Finds the largest and smallest elements in int and double arrays.
 * Locations use zero-based [row, column] indexes. Ties keep the first
 * occurrence in row order. Input must contain at least one element;
 * rows must be non-null and non-empty. Double values must not be NaN.
 * Invalid input is rejected with an IllegalArgumentException.
 */
public class HubbardModule5 {
    /** Demonstrates all four overloaded methods. */
    public static void main(String[] args) {
        int[][] integers = {{12, -4, 7}, {25, 3, 18}, {9, 0, -12}};
        double[][] decimals = {{2.5, -3.7, 8.2}, {14.6, 0.5, -9.8}, {6.4, 11.1, 3.3}};

        System.out.println("Integer array:");
        for (int[] row : integers) {
            System.out.println(Arrays.toString(row));
        }
        System.out.println("Largest location: " + Arrays.toString(locateLargest(integers)));
        System.out.println("Smallest location: " + Arrays.toString(locateSmallest(integers)));

        System.out.println("\nDouble array:");
        for (double[] row : decimals) {
            System.out.println(Arrays.toString(row));
        }
        System.out.println("Largest location: " + Arrays.toString(locateLargest(decimals)));
        System.out.println("Smallest location: " + Arrays.toString(locateSmallest(decimals)));
        System.out.println("\nLocations use zero-based [row, column] indexes.");

        // Demonstrate that invalid input is handled without ending the program.
        System.out.println("\nInput validation demonstrations:");
        demonstrateValidation("Null integer array", () -> locateLargest((int[][]) null));
        demonstrateValidation("Empty double array", () -> locateSmallest(new double[0][]));
        demonstrateValidation("Null row", () -> locateSmallest(new int[][] {{1}, null}));
        demonstrateValidation("Empty row", () -> locateLargest(new int[][] {{1}, {}}));
        demonstrateValidation("NaN value", () -> locateLargest(new double[][] {{1.0, Double.NaN}}));
    }

    /**
     * Finds the largest value in a two-dimensional double array.
     * @param arrayParam a non-empty array with non-null, non-empty rows and no NaN values
     * @return the first matching location as [row, column]
     * @throws IllegalArgumentException if the input violates the array requirements
     */
    public static int[] locateLargest(double[][] arrayParam) {
        validateArray(arrayParam);
        int[] location = {0, 0};
        double best = arrayParam[0][0];

        // Visit every element; strict comparison preserves the first tie.
        for (int row = 0; row < arrayParam.length; row++) {
            for (int column = 0; column < arrayParam[row].length; column++) {
                if (arrayParam[row][column] > best) {
                    best = arrayParam[row][column];
                    location[0] = row;
                    location[1] = column;
                }
            }
        }
        return location;
    }

    /**
     * Finds the largest value in a two-dimensional int array.
     * @param arrayParam a non-empty array with non-null, non-empty rows
     * @return the first matching location as [row, column]
     * @throws IllegalArgumentException if the input violates the array requirements
     */
    public static int[] locateLargest(int[][] arrayParam) {
        validateArray(arrayParam);
        int[] location = {0, 0};
        int best = arrayParam[0][0];

        // Visit every element; strict comparison preserves the first tie.
        for (int row = 0; row < arrayParam.length; row++) {
            for (int column = 0; column < arrayParam[row].length; column++) {
                if (arrayParam[row][column] > best) {
                    best = arrayParam[row][column];
                    location[0] = row;
                    location[1] = column;
                }
            }
        }
        return location;
    }

    /**
     * Finds the smallest value in a two-dimensional double array.
     * @param arrayParam a non-empty array with non-null, non-empty rows and no NaN values
     * @return the first matching location as [row, column]
     * @throws IllegalArgumentException if the input violates the array requirements
     */
    public static int[] locateSmallest(double[][] arrayParam) {
        validateArray(arrayParam);
        int[] location = {0, 0};
        double best = arrayParam[0][0];

        // Visit every element; strict comparison preserves the first tie.
        for (int row = 0; row < arrayParam.length; row++) {
            for (int column = 0; column < arrayParam[row].length; column++) {
                if (arrayParam[row][column] < best) {
                    best = arrayParam[row][column];
                    location[0] = row;
                    location[1] = column;
                }
            }
        }
        return location;
    }

    /**
     * Finds the smallest value in a two-dimensional int array.
     * @param arrayParam a non-empty array with non-null, non-empty rows
     * @return the first matching location as [row, column]
     * @throws IllegalArgumentException if the input violates the array requirements
     */
    public static int[] locateSmallest(int[][] arrayParam) {
        validateArray(arrayParam);
        int[] location = {0, 0};
        int best = arrayParam[0][0];

        // Visit every element; strict comparison preserves the first tie.
        for (int row = 0; row < arrayParam.length; row++) {
            for (int column = 0; column < arrayParam[row].length; column++) {
                if (arrayParam[row][column] < best) {
                    best = arrayParam[row][column];
                    location[0] = row;
                    location[1] = column;
                }
            }
        }
        return location;
    }
    /** Validates the outer array and each row before any element is accessed. */
    private static void validateArray(int[][] arrayParam) {
        validateOuterArray(arrayParam);
        for (int row = 0; row < arrayParam.length; row++) {
            if (arrayParam[row] == null || arrayParam[row].length == 0) {
                throw new IllegalArgumentException("Row " + row + " must not be null or empty.");
            }
        }
    }

    /** Validates double arrays, including values that cannot be compared. */
    private static void validateArray(double[][] arrayParam) {
        validateOuterArray(arrayParam);
        for (int row = 0; row < arrayParam.length; row++) {
            if (arrayParam[row] == null || arrayParam[row].length == 0) {
                throw new IllegalArgumentException("Row " + row + " must not be null or empty.");
            }
            for (int column = 0; column < arrayParam[row].length; column++) {
                if (Double.isNaN(arrayParam[row][column])) {
                    throw new IllegalArgumentException("NaN is not allowed at [" + row
                            + ", " + column + "].");
                }
            }
        }
    }

    /** Both primitive two-dimensional array types can be validated as Object[]. */
    private static void validateOuterArray(Object[] arrayParam) {
        if (arrayParam == null || arrayParam.length == 0) {
            throw new IllegalArgumentException("The array must not be null or empty.");
        }
    }

    /** Catches expected validation errors and reports them to the console. */
    private static void demonstrateValidation(String description, Runnable example) {
        try {
            example.run();
            System.err.println(description + ": FAILED - invalid input was accepted.");
        } catch (IllegalArgumentException exception) {
            System.err.println(description + ": " + exception.getMessage());
        }
    }
}
