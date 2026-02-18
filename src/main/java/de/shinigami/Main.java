package de.shinigami;

import java.util.Random;

public class Main {
    private static final Random RANDOM = new Random();

    public static void main(String[] args) {
        final long seed = RANDOM.nextLong();
        // System.out.println("Using seed: " + seed);
        RANDOM.setSeed(seed);

        int playerAWins = 0;
        int playerBWins = 0;
        int draws = 0;

        final int rounds = 100;

        final Move playerAMove = Move.PAPER;

        for (int i = 0; i < rounds; i++) {
            final Move playerBMove = generateRandomMove();

            if (playerAMove == playerBMove) {
                draws++;
            } else if (playerAMove == Move.STONE && playerBMove == Move.SCISSORS ||
                    playerAMove == Move.PAPER && playerBMove == Move.STONE ||
                    playerAMove == Move.SCISSORS && playerBMove == Move.PAPER) {
                playerAWins++;
            } else {
                playerBWins++;
            }
        }

        System.out.println("Number of wins by Player A: " + playerAWins);
        System.out.println("Number of wins by Player B: " + playerBWins);
        System.out.println("Number of draws: " + draws);
    }

    /**
     * An array containing all possible moves in the game, used for random move generation.
     */
    private static final Move[] POSSIBLE_MOVES = Move.values();

    /**
     * Generates a random move for a player.
     * 
     * @return a randomly selected move from the available moves.
     */
    private static Move generateRandomMove() {
        int index = RANDOM.nextInt(POSSIBLE_MOVES.length);
        return POSSIBLE_MOVES[index];
    }
}