import java.util.Random;
public class UC7 {

    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };
    static char computerSymbol = 'O';

    public static void main(String[] args) {
        computerMove();
    }

    static void computerMove() {
        Random random = new Random();
        int slot;
        int row, col;
        do {
            slot = random.nextInt(9) + 1; // Generate slot 1–9
            row = (slot - 1) / 3;         // Convert slot to row
            col = (slot - 1) % 3;         // Convert slot to column
        } while (board[row][col] != '-'); // Repeat if slot is taken

        // Place the computer's symbol on the board
        board[row][col] = computerSymbol;

        System.out.println("Computer chose slot: " + slot);
        printBoard();
    }

    static void printBoard() {
        for (char[] row : board) {
            for (char cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }
}