
package com.mycompany.tic_tac_toe;
import java.util.Scanner;
public class Tic_Tac_Toe {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        char again;

        do {
            
            char[] board = {'1', '2', '3', '4', '5', '6', '7', '8', '9'};

            char player = 'X';
            boolean won = false;

            
            for (int turn = 1; turn <= 9; turn++) {
                printBoard(board);

                
                int choice = 0;
                boolean validMove = false;

                while (!validMove) {
                    System.out.print("Player " + player + ", choose (1-9): ");

                    if (!input.hasNextInt()) {
                        input.next();
                        System.out.println("Please enter a number!");
                    } else {
                        choice = input.nextInt();

                        if (choice < 1 || choice > 9) {
                            System.out.println("Invalid number! Pick 1-9.");
                        } else if (board[choice - 1] == 'X' || board[choice - 1] == 'O') {
                            System.out.println("Already occupied!");
                        } else {
                            validMove = true;
                        }
                    }
                }

                
                board[choice - 1] = player;

            
                if (checkWin(board, player)) {
                    won = true;
                    break;
                }

               
                if (player == 'X') {
                    player = 'O';
                } else {
                    player = 'X';
                }
            }

            System.out.println("\nFinal Board:");
            printBoard(board);

            if (won) {
                System.out.println("Player " + player + " wins!");
            } else {
                System.out.println("It's a draw!");
            }

            
            System.out.print("Do you want to play again? (Y/N): ");
            again = input.next().charAt(0);

        } while (again == 'Y' || again == 'y');

        System.out.println("Thanks for playing!");
        input.close();
    }

 
    public static void printBoard(char[] board) {
        System.out.println();
        System.out.println(" " + board[0] + " | " + board[1] + " | " + board[2]);
        System.out.println("---+---+---");
        System.out.println(" " + board[3] + " | " + board[4] + " | " + board[5]);
        System.out.println("---+---+---");
        System.out.println(" " + board[6] + " | " + board[7] + " | " + board[8]);
        System.out.println();
    }

   
    public static boolean checkWin(char[] board, char p) {
      
        if (board[0] == p && board[1] == p && board[2] == p) return true;
        if (board[3] == p && board[4] == p && board[5] == p) return true;
        if (board[6] == p && board[7] == p && board[8] == p) return true;

        
        if (board[0] == p && board[3] == p && board[6] == p) return true;
        if (board[1] == p && board[4] == p && board[7] == p) return true;
        if (board[2] == p && board[5] == p && board[8] == p) return true;

      
        if (board[0] == p && board[4] == p && board[8] == p) return true;
        if (board[2] == p && board[4] == p && board[6] == p) return true;

        return false;
    }
}