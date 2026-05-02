import java.util.*;

public class UC8 {

    static char[][] board = {{'-','-','-'},{'-','-','-'},{'-','-','-'}};
    static boolean isHumanTurn = true;
    static boolean gameOver = false;
    static Scanner sc = new Scanner(System.in);  // ← single shared Scanner

    public static void main(String[] args) {
        while (!gameOver) {
            if (isHumanTurn) {
                humanMove();
            } else {
                computerMove();
            }
            if (checkWin('X')) {
                System.out.println("Human wins!");
                gameOver = true;
            } else if (checkWin('O')) {
                System.out.println("Computer wins!");
                gameOver = true;
            } else if (checkDraw()) {
                System.out.println("It's a draw!");
                gameOver = true;
            } else {
                isHumanTurn = !isHumanTurn;
            }
        }
        sc.close();  // ← closed once when game ends
    }

    static void humanMove() {
        int s, r, c;
        do {
            System.out.print("Your slot (1-9): ");
            s = sc.nextInt();
            r = (s - 1) / 3;
            c = (s - 1) % 3;
        } while (s < 1 || s > 9 || board[r][c] != '-');
        board[r][c] = 'X';
    }

    static void computerMove() {
        Random rand = new Random();
        int s, r, c;
        do {
            s = rand.nextInt(9) + 1;
            r = (s - 1) / 3;
            c = (s - 1) % 3;
        } while (board[r][c] != '-');
        board[r][c] = 'O';
        System.out.println("Computer chose slot: " + s);
    }

    static boolean checkWin(char p) {
        for (int i = 0; i < 3; i++)
            if (board[i][0]==p && board[i][1]==p && board[i][2]==p) return true;
        for (int i = 0; i < 3; i++)
            if (board[0][i]==p && board[1][i]==p && board[2][i]==p) return true;
        if (board[0][0]==p && board[1][1]==p && board[2][2]==p) return true;
        if (board[0][2]==p && board[1][1]==p && board[2][0]==p) return true;
        return false;
    }

    static boolean checkDraw() {
        for (char[] row : board)
            for (char cell : row)
                if (cell == '-') return false;
        return true;
    }
}