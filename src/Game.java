import java.util.Scanner;

public class Game {
    private Board board;
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private final Scanner scanner;
    private boolean gameRunning;

    public Game(Scanner scanner) {
        this.scanner = scanner;
        this.board = new Board();
        this.gameRunning = true;
        initializePlayers();
        this.currentPlayer = player1;
    }

    private void initializePlayers() {
        System.out.print("Введите имя первого игрока (X): ");
        String name1 = scanner.nextLine();
        if (name1.trim().isEmpty()) {
            name1 = "Игрок 1";
        }
        
        System.out.print("Введите имя второго игрока (0): ");
        String name2 = scanner.nextLine();
        if (name2.trim().isEmpty()) {
            name2 = "Игрок 2";
        }

        this.player1 = new HumanPlayer(name1, 'X', scanner);
        this.player2 = new HumanPlayer(name2, '0', scanner);
    }

    public void startGame() {
        System.out.println("\n=== КРЕСТИКИ-НОЛИКИ ===");
        System.out.println("Игрок 1: " + player1.getName() + " (" + player1.getMark() + ")");
        System.out.println("Игрок 2: " + player2.getName() + " (" + player2.getMark() + ")");
        System.out.println("\nДля хода вводите координаты от 1 до 3");

        while (gameRunning) {
            board.displayBoard();
            
            // Ход текущего игрока
            System.out.println("Ход " + currentPlayer.getName() + " (" + currentPlayer.getMark() + ")");
            currentPlayer.makeMove(board);
            
            // Проверка условий окончания игры
            if (board.checkWin()) {
                board.displayBoard();
                System.out.println("Поздравляем! " + currentPlayer.getName() + " выиграл!");
                gameRunning = false;
            } else if (board.isFull()) {
                board.displayBoard();
                System.out.println("Ничья! Игровое поле заполнено.");
                gameRunning = false;
            } else {
                // Смена игрока
                switchPlayer();
            }
        }
        
        askForReplay();
    }

    private void switchPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    private void askForReplay() {
        System.out.print("\nХотите сыграть еще раз? (y/n): ");
        String response = scanner.nextLine().toLowerCase();
        
        if (response.equals("y") || response.equals("yes") || response.equals("д")) {
            // Создаем новую игру
            this.board = new Board();
            this.gameRunning = true;
            this.currentPlayer = player1;
            startGame();
        } else {
            System.out.println("Спасибо за игру!");
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Game game = new Game(scanner);
            game.startGame();
        }
    }
}