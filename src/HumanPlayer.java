import java.util.Scanner;

public class HumanPlayer extends Player {
    private final Scanner scanner;

    public HumanPlayer(String name, char mark, Scanner scanner) {
        super(name, mark);
        this.scanner = scanner;
    }

    @Override
    public void makeMove(Board board) {
        int row, col;
        boolean validMove = false;

        while (!validMove) {
            System.out.println(name + ", ваш ход (" + mark + "). Введите строку и столбец (1-3):");
            
            try {
                System.out.print("Строка: ");
                String rowInput = scanner.nextLine().trim();
                System.out.print("Столбец: ");
                String colInput = scanner.nextLine().trim();

                // Проверка на пустой ввод
                if (rowInput.isEmpty() || colInput.isEmpty()) {
                    System.out.println("Ошибка: координаты не могут быть пустыми!");
                    continue;
                }

                row = Integer.parseInt(rowInput) - 1;
                col = Integer.parseInt(colInput) - 1;

                if (board.isValidMove(row, col)) {
                    if (board.placeMark(row, col, mark)) {
                        validMove = true;
                        System.out.println("Ход принят!");
                    } else {
                        System.out.println("Ошибка при размещении метки!");
                    }
                } else {
                    if (row < 0 || row > 2 || col < 0 || col > 2) {
                        System.out.println("Неверные координаты! Введите числа от 1 до 3.");
                    } else {
                        System.out.println("Эта клетка уже занята! Попробуйте другую.");
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка ввода! Введите целые числа от 1 до 3.");
            } catch (Exception e) {
                System.out.println("Произошла ошибка: " + e.getMessage());
            }
        }
    }
}