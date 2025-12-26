package tictactoe;

import java.util.Scanner;

public class Main {
    public static Scanner scanner = new Scanner(System.in);
    public static String data = "_________";

    public static void draw() {
        System.out.println("---------");
        for (int i = 0; i < 3; i++) {
            System.out.println("| " + data.charAt(3 * i) + " " + data.charAt(3 * i + 1) + " " + data.charAt(3 * i + 2) + " |");
        }
        System.out.println("---------");
    }

    public static boolean checkRows(String c) {
        for (int i = 0; i < 3; i++) {
            String left = String.valueOf(data.charAt(3 * i));
            String middle = String.valueOf(data.charAt(3 * i + 1));
            String right = String.valueOf(data.charAt(3 * i + 2));
            if (left.equals(c) && middle.equals(c) && right.equals(c)) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkColumns(String c) {
        for (int i = 0; i < 3; i++) {
            String top = String.valueOf(data.charAt(i));
            String middle = String.valueOf(data.charAt(i + 3));
            String down = String.valueOf(data.charAt(i + 6));
            if (top.equals(c) && middle.equals(c) && down.equals(c)) {
                return true;
            }
        }
        return false;
    }

    public static boolean checkDiagonal(String c) {
        String topLeft = String.valueOf(data.charAt(0));
        String middle = String.valueOf(data.charAt(4));
        String downRight = String.valueOf(data.charAt(8));
        if (topLeft.equals(c) && middle.equals(c) && downRight.equals(c)) {
            return true;
        }

        String topRight = String.valueOf(data.charAt(2));
        String downLeft = String.valueOf(data.charAt(6));
        if (topRight.equals(c) && middle.equals(c) && downLeft.equals(c)) {
            return true;
        }

        return false;
    }

    public static boolean isWinner(String c) {
        return checkRows(c) || checkColumns(c) || checkDiagonal(c);
    }

    public static boolean isWon() {
        return isWinner("X") || isWinner("O");
    }

    public static boolean isDraw() {
        return !data.contains("_") && !isWon();
    }

    public static boolean isFinished() {
        return data.contains("_") && !isWon();
    }

    public static boolean isImpossible() {
        if (isWinner("X") && isWinner("O")) {
            return true;
        }
        int numX = 0;
        int numO = 0;
        for (int i = 0; i < 9; i++) {
            if (String.valueOf(data.charAt(i)).equals("X")) {
                numX++;
            } else if (String.valueOf(data.charAt(i)).equals("O")) {
                numO++;
            }
        }
        if (Math.abs(numX - numO) > 1) {
            return true;
        }
        return false;
    }

    public static void result() {
        isFinished();
        isDraw();
        isWon();
        isImpossible();
    }

    public static void input() {
        String c = "X";
        while (data.contains("_") && !isWon()) {
            String str = scanner.nextLine();
            String[] arr = str.split(" ");
            if (!arr[0].matches("\\d") || !arr[1].matches("\\d")) {
                System.out.println("You should enter numbers!");
                continue;
            }
            int x = Integer.parseInt(arr[0]);
            int y = Integer.parseInt(arr[1]);
            if (x < 1 || x > 3 || y < 1 || y > 3) {
                System.out.println("Coordinates should be from 1 to 3!");
                continue;
            }
            x--;
            y--;
            int coordinates = 3 * x + y;
            if (!String.valueOf(data.charAt(coordinates)).equals("_")) {
                System.out.println("This cell is occupied! Choose another one!");
                continue;
            }
            data = data.substring(0, coordinates) + c + data.substring(coordinates + 1);
            if (c.equals("X")) {
                c = "O";
            } else {
                c = "X";
            }
            draw();
        }
    }

    public static void main(String[] args) {
        draw();
        input();
        if (isWinner("X")) {
            System.out.println("X wins");
        } else if (isWinner("O")) {
            System.out.println("O wins");
        } else if (isDraw()) {
            System.out.println("Draw");
        }
    }
}
