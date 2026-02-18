# JRockPaperScissor

A simple simulation of the classic game Rock Paper Scissors in Java.

## How to Run

1. Clone the repository to your local machine.
2. Navigate to the project directory.
3. Compile the Java files using `javac src/main/java/de/shinigami/*.java`.
4. Run the main class using `java -cp src/main/java de.shinigami.Main`.

## Game Logic

The game simulates 100 rounds of Rock Paper Scissors between two players. Player A always chooses "Paper", while Player B randomly selects between "Rock", "Paper", and "Scissors". The program keeps track of the number of wins for each player and the number of draws, and prints the results at the end of the simulation.

## Code Structure

- `Move.java`: An enum representing the possible moves (Rock, Paper, Scissors).
- `Main.java`: The main class that contains the game logic and the simulation.
