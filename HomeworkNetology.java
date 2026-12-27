import java.util.Random;
import java.util.Scanner;

public class HomeworkNetology {
    public static final int SIZE = 8;

    static void main() {
        Scanner scanner = new Scanner(System.in);
        int[][] colors = new int[SIZE][SIZE];
        Random random = new Random();
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                colors[i][j] = random.nextInt(256);
            }
        }
        System.out.println("Исходная матрица:");
        printMatrix(colors);
        System.out.println("Введите количество градусов для выбора угла поворота матрицы: 90, 180, 270");
        String angleStr = scanner.nextLine();
        int angle = Integer.parseInt(angleStr);
        if (angle != 90 && angle != 180 && angle != 270) {
            System.out.println("Введён некорректный угол");
            return;
        }
        int rotations = angle / 90;
        for (int k = 0; k < rotations; k++) {
            int[][] rotatedColors = new int[SIZE][SIZE];
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    rotatedColors[i][j] = colors[SIZE - 1 - j][i];
                }
            }
            colors = rotatedColors;
        }
        System.out.println();
        System.out.println("Матрица после поворота на " + angle + " градусов:");
        printMatrix(colors);
    }

    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.format("%4d", matrix[i][j]);
            }
            System.out.println();
        }
    }
}