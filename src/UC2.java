import java.util.Random;
public class UC2 {
    static boolean isHumanTurn;
    static char humanSymbol;
    static char computerSymbol;
    static final char SYMBOL_X = 'X';
    static final char SYMBOL_O = 'O';
    public static void main(String[] args) {
        tossAndAssignSymbols();
        displayTossResult();
    }
    static void tossAndAssignSymbols() {
        Random random = new Random();
        int tossResult = random.nextInt(2);
        if (tossResult == 0) {
            // Human starts first
            isHumanTurn = true;
            humanSymbol = SYMBOL_X;
            computerSymbol = SYMBOL_O;
        } else {
            // Computer starts first
            isHumanTurn = false;
            humanSymbol = SYMBOL_O;
            computerSymbol = SYMBOL_X;
        }
    }
    static void displayTossResult() {
        System.out.println("===== Toss Result =====");
        if (isHumanTurn) {
            System.out.println("Human will play first.");
        } else {
            System.out.println("Computer will play first.");
        }
        System.out.println("Human Symbol: " + humanSymbol);
        System.out.println("Computer Symbol: " + computerSymbol);
    }
}