Sudoku Graph Solver

A Java program that solves N by N Sudoku puzzles where N is a perfect square, like 9, 16, 25, or 36. It uses a graph based backtracking approach.

How it works

Each cell in the grid is treated as a node in a graph. Two cells are connected as neighbors if they share a row, column, or box, meaning they cannot hold the same value. The solver fills in empty cells while respecting these constraints, backtracking whenever it hits a dead end.

Project structure

Main.java sets up the board size, places the initial given values, and runs the solver.

Matrica.java is the core solver class. It builds the neighbor relationships between cells using odrediSusede, attempts to solve the puzzle using resi, and prints the result using ispisiMatricu.

Requirements

Java, JDK 8 or later.

Running it

Compile and run Main.java from your IDE or from the command line.

javac Main.java Matrica.java
java Main
