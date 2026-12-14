Prince Hubbard - CSD402 - Module 5.2 (Revised)

Compile and run from this folder using a Java JDK:
  javac HubbardModule5.java
  java HubbardModule5

Expected locations (zero-based row, column):
Integer largest: [1, 0] (25)
Integer smallest: [2, 2] (-12)
Double largest: [1, 0] (14.6)
Double smallest: [1, 2] (-9.8)

Revision: input validation and exception handling
All four public static overloaded methods validate the input before
accessing elements. Null arrays, empty arrays, null rows, empty rows,
and NaN values in double arrays are rejected with clear
IllegalArgumentException messages. The main method demonstrates five
invalid inputs, catches the exceptions, and reports them to System.err
without terminating unexpectedly. Equal values return the first occurrence
in row order. Non-empty ragged arrays remain supported.

Testing: 40 checks passed, covering all four methods, the original sample
arrays, ragged arrays, ties, single-element arrays, and invalid inputs.

Repository: https://github.com/stamina4days/csd-402
