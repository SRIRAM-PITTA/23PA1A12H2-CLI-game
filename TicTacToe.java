
import java.util.Scanner;

/**
 * Tic Tac Toe - Two-player command-line game in Java Players take turns placing
 * 'X' or 'O' on a 3x3 grid. First to get 3 in a row (horizontal, vertical,
 * diagonal) wins. If board fills without a winner → draw.
 */
public class TicTacToe {

    // The game board: ' ' = empty, 'X' or 'O' = played
    private static char[][] board = new char[3][3];

    // Player information
    private static String playerXName;
    private static String playerOName;

    // Current player ('X' starts)
    private static char currentPlayer = 'X';

    // Scanner for user input
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("     Welcome to Tic Tac Toe!     ");
        System.out.println("=====================================");
        System.out.println("This is a two-player game.\n");

        // Get player names
        System.out.print("Enter name for Player X: ");
        playerXName = scanner.nextLine().trim();
        if (playerXName.isEmpty()) {
            playerXName = "Player X";
        }

        System.out.print("Enter name for Player O: ");
        playerOName = scanner.nextLine().trim();
        if (playerOName.isEmpty()) {
            playerOName = "Player O";
        }

        System.out.println("\nGreat! " + playerXName + " will play as X");
        System.out.println(playerOName + " will play as O\n");

        System.out.println("How to play:");
        System.out.println(" - Enter row and column (0-based indexing)");
        System.out.println(" - Example: '0 1' → places mark at row 0, column 1");
        System.out.println(" - Rows and columns must be 0, 1, or 2");
        System.out.println(" - You cannot place on an occupied cell");
        System.out.println("=====================================\n");

        boolean playAgain = true;
        while (playAgain) {
            initializeBoard();
            currentPlayer = 'X';
            playOneGame();

            System.out.print("\nDo you want to play again? (yes/no): ");
            String response = scanner.next().trim().toLowerCase();
            scanner.nextLine(); // consume leftover newline

            playAgain = response.startsWith("y");
            if (playAgain) {
                System.out.println("\nStarting a new game...\n");
            }
        }

        System.out.println("Thanks for playing! Goodbye.");
        scanner.close();
    }

    private static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    private static void playOneGame() {
        boolean gameEnded = false;

        while (!gameEnded) {
            printBoard();
            String currentName = (currentPlayer == 'X') ? playerXName : playerOName;
            System.out.println(currentName + "'s turn (" + currentPlayer + ")");

            int row = -1, col = -1;
            boolean validMove = false;

            while (!validMove) {
                System.out.print("Enter row and column (e.g., 1 2): ");

                if (scanner.hasNextInt()) {
                    row = scanner.nextInt();

                    if (scanner.hasNextInt()) {
                        col = scanner.nextInt();

                        if (row >= 0 && row < 3 && col >= 0 && col < 3) {
                            if (board[row][col] == ' ') {
                                validMove = true;
                            } else {
                                System.out.println("Cell already occupied! Try again.");
                            }
                        } else {
                            System.out.println("Invalid position! Row and column must be 0, 1, or 2.");
                        }
                    } else {
                        System.out.println("Invalid input! Please enter two numbers.");
                        scanner.next(); // clear invalid token
                    }
                } else {
                    System.out.println("Invalid input! Please enter numbers.");
                    scanner.next(); // clear invalid token
                }
            }
            scanner.nextLine(); // consume newline after valid input

            // Place mark
            board[row][col] = currentPlayer;

            // Check win or draw
            if (checkWin(currentPlayer)) {
                printBoard();
                System.out.println("=====================================");
                System.out.println(currentName + " WINS!");
                System.out.println("=====================================");
                gameEnded = true;
            } else if (isBoardFull()) {
                printBoard();
                System.out.println("=====================================");
                System.out.println("It's a DRAW!");
                System.out.println("=====================================");
                gameEnded = true;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }
    }

    private static void printBoard() {
        System.out.println("\n Current Board:");
        System.out.println("    0   1   2");
        System.out.println("  +---+---+---+");

        for (int i = 0; i < 3; i++) {
            System.out.print(i + " | ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j]);
                if (j < 2) {
                    System.out.print(" | ");
                }
            }
            System.out.println(" |");

            if (i < 2) {
                System.out.println("  +---+---+---+");
            }
        }
        System.out.println("  +---+---+---+\n");
    }

    private static boolean checkWin(char player) {
        // Rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
                return true;
            }
        }

        // Columns
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == player && board[1][j] == player && board[2][j] == player) {
                return true;
            }
        }

        // Main diagonal
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            return true;
        }

        // Anti-diagonal
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            return true;
        }

        return false;
    }

    private static boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}
