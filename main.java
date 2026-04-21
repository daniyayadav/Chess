
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

class Chess {
    String[][] board = new String[8][8];

    public Chess() {
        setupBoard();
    }

    public void setupBoard() {
        // Initialize empty
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                board[i][j] = "";
            }
        }

        // Pawns
        for (int i = 0; i < 8; i++) {
            board[1][i] = "♟";
            board[6][i] = "♙";
        }

        // Rooks
        board[0][0] = board[0][7] = "♜";
        board[7][0] = board[7][7] = "♖";

        // Knights
        board[0][1] = board[0][6] = "♞";
        board[7][1] = board[7][6] = "♘";

        // Bishops
        board[0][2] = board[0][5] = "♝";
        board[7][2] = board[7][5] = "♗";

        // Queens
        board[0][3] = "♛";
        board[7][3] = "♕";

        // Kings
        board[0][4] = "♚";
        board[7][4] = "♔";
    }

    public void move(int x1, int y1, int x2, int y2) {
        board[x2][y2] = board[x1][y1];
        board[x1][y1] = "";
    }

    public void generateHTML() {
        try {
            FileWriter fw = new FileWriter("index.html");

            fw.write("<!DOCTYPE html>\n<html>\n<head>\n");
            fw.write("<link rel='stylesheet' href='style.css'>\n");
            fw.write("</head>\n<body>\n");
            fw.write("<h1>Chess Game</h1>\n");
            fw.write("<div class='board'>\n");

            for (int i = 0; i < 8; i++) {
                for (int j = 0; j < 8; j++) {

                    String color = ((i + j) % 2 == 0) ? "white" : "black";

                    fw.write("<div class='" + color + "'>");
                    fw.write(board[i][j]);
                    fw.write("</div>\n");
                }
            }

            fw.write("</div>\n</body>\n</html>");
            fw.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

public class main {
    public static void main(String[] args) {

        Chess game = new Chess();
        Scanner sc = new Scanner(System.in);

        while (true) {
            game.generateHTML();
            System.out.println("Board updated! Refresh index.html");

            System.out.println("Enter move (x1 y1 x2 y2): ");
            int x1 = sc.nextInt();
            int y1 = sc.nextInt();
            int x2 = sc.nextInt();
            int y2 = sc.nextInt();

            game.move(x1, y1, x2, y2);
        }
    }
}
