import java.sql.SQLOutput;
import java.util.Scanner;
public class TicTacToe {

    private static final int ROWS = 3;

    private static final int COLS = 3;

    private static String board [][] = new String[ROWS][COLS];


    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        boolean gameLoop = true;

        boolean turnLoop;

        boolean validSpace;

        int rowMove;

        int colMove;

        boolean endGame = false;

        do {

            clearBoard();

            String player = "X";

            turnLoop = true;

            do {

                display();

                do {

                    rowMove = SafeInput.getRangedInt(scan, "Player "+player+", please enter the row for your move [1-3]", 1,3) - 1;

                    colMove = SafeInput.getRangedInt(scan, "Player "+player+", please enter the column for your move [1-3]", 1,3) - 1;

                    validSpace = isValidMove(rowMove, colMove);

                } while (!validSpace);

                board[rowMove][colMove] = player;

                if (isWin(player)) {

                    turnLoop = false;

                    System.out.println("Player "+player+" wins!");

                    display();

                }
                else if (isTie()) {

                    turnLoop = false;

                    System.out.println("The game is a tie!");

                    display();

                }
                else {

                    turnLoop = true;

                }

                if (player == "X") {

                    player = "O";

                }
                else {

                    player = "X";

                }

            } while (turnLoop);

            gameLoop = SafeInput.getYNConfirm(scan, "Would you like to play again? [Y/N]");

        }while (gameLoop == true); //game loop

    }

    private static void clearBoard() {

        for (int row = 0; row < board.length; row++) {

            for (int column = 0; column < board[row].length; column++) {

                board[row][column] = " ";

            }

        }

    }// sets all the board elements to a space

    private static void display() {

        for (int row = 0; row < board.length; row++) {

            for (int column = 0; column < board[row].length; column++) {

                System.out.print(board[row][column]);

                if (column < (board[row].length - 1)) {

                    System.out.print(" | ");

                }
                else {

                    System.out.println();

                }

            }

            if (row < (board.length - 1)) {

                System.out.println("---------");

            }
        }

    }// shows the Tic Tac Toe game used as part of the prompt for the users move choice…

    private static boolean isValidMove(int row, int col) {

        boolean validMove;

        if (board[row][col].equals("X") || board[row][col].equals("O")){

            validMove = false;

            System.out.println("That space is already filled...");

        }
        else {

            validMove = true;

        }

        return validMove;

    }// returns true if there is a space at the given proposed move coordinates which means it is a legal move.

    private static boolean isWin(String player) {

        boolean gameWon;

        boolean colWin = isColWin(player);

        boolean rowWin = isRowWin(player);

        boolean diagonalWin = isDiagnalWin(player);

        if (colWin || rowWin || diagonalWin) {

            gameWon = true;

        }
        else {

            gameWon = false;

        }
        return gameWon;

    }// checks to see if there is a win state on the current board for the specified player (X or O) This method in turn calls three additional methods that break down the 3 kinds of wins that are possible.

    private static boolean isColWin(String player) {

        boolean colWin;

        if (((board[0][0] == player) && (board[1][0] == player) && (board[2][0] == player)) || ((board[0][1] == player) && (board[1][1] == player) && (board[2][1] == player)) || ((board[0][2] == player) && (board[1][2] == player) && (board[2][2] == player))){

            colWin = true;

        }
        else {

            colWin = false;

        }

        return colWin;

    }// checks for a col win for specified player

    private static boolean isRowWin(String player) {

        boolean rowWin;

        if (((board[0][0] == player) && (board[0][1] == player) && (board[0][2] == player)) || ((board[1][0] == player) && (board[1][1] == player) && (board[1][2] == player)) || ((board[2][0] == player) && (board[2][1] == player) && (board[2][2] == player))){

            rowWin = true;

        }
        else {

            rowWin = false;

        }

        return rowWin;

    }// checks for a row win for the specified player

    private static boolean isDiagnalWin(String player) {

        boolean DiagonalWin;

        if (((board[0][0] == player) && (board[1][1] == player) && (board[2][2] == player)) || ((board[0][2] == player) && (board[1][1] == player) && (board[2][0] == player))){

            DiagonalWin = true;

        }
        else {

            DiagonalWin = false;

        }

        return DiagonalWin;

    }// checks for a diagonal win for the specified player

    private static boolean isTie() {

        int tieCounter = 0;

        boolean gameTie;

        for (int row = 0; row < board.length; row++) {

            for (int column = 0; column < board[row].length; column++) {

                if ((board[row][column] == "X") || (board[row][column] == "O")) {

                    tieCounter++;

                }

            }

        }

        if (tieCounter == 9) {

            gameTie = true;

        }
        else {

            gameTie = false;

        }

        return gameTie;

    }// checks for a tie condition: all spaces on the board are filled OR there is an X and an O in every win vector (i.e. all possible 8 wins are blocked by having both and X and an O in them.)
}
