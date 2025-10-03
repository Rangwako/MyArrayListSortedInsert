# MyArrayList with insertSorted() Method

This Java project implements a custom `MyArrayList` class and adds an `insertSorted()` method. This method is designed to efficiently insert a new object into an array that is already sorted, ensuring the array remains sorted after the insertion. The project also includes a test program to thoroughly verify the functionality of the `insertSorted()` method using the `Integer` wrapper class.

## Project Structure

The project is expected to consist of the following Java files:

*   `MyArrayList.java`: The custom ArrayList class containing the `insertSorted()` method.
*   `Driver.java` (or `TestInsertSorted.java`): A test program to demonstrate and test the `insertSorted()` method.

## Features

*   Implements a custom `MyArrayList` class.
*   Includes an `insertSorted(Object obj)` method that inserts an object into its correct sorted position in an already sorted `MyArrayList`.
*   Assumes the list is sorted before calling `insertSorted()`.
*   Provides a test program that uses the `Integer` wrapper class to test the `insertSorted()` method with various scenarios (e.g., inserting at the beginning, middle, end, with duplicates, etc.).

## How to Compile and Run

1.  Save the Java files (`MyArrayList.java`, `Driver.java` or `TestInsertSorted.java`) in the same directory.
2.  Compile the Java files using a Java Development Kit (JDK). You can use a batch file like `run.bat` (provided below for Windows) or the following commands in a terminal:

    ```bash
    javac MyArrayList.java
    javac Driver.java  # Or javac TestInsertSorted.java
    ```

3.  Run the test program:

    ```bash
    java Driver  # Or java TestInsertSorted
    ```

## `run.bat` (for Windows)

```batch
javac MyArrayList.java
javac Driver.java
java Driver
