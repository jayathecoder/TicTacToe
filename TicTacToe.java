import java.util.*;
public class TicTacToe {
    int[][] board;
    int player, n;

    TicTacToe(int n){
        board = new int[n][n];
        player = 1;
        this.n = n;
        System.out.println("Board initialized!");
    }

    public int move(int row, int col, int move){

        if(row < 0 || row >= n || col < 0 || col >= n || board[row][col] != 0){
            System.out.println("Invalid move, try again!");
            return 0;
        }

        board[row][col] = move;

        boolean win = true;
        // row
        for(int j = 0; j < n; j++){
            if(board[row][j] != move)
                win = false;
        }
        if(win) return player;


        // column
        win = true;
        for(int i = 0; i < n; i++){
            if(board[i][col] != move)
                win = false;
        }
        if(win) return player;

        // main diagonal
        if(row == col){
            win = true;
            for(int i = 0; i < n; i++){
                if(board[i][i] != move){
                    win = false;
                    break;
                }
            }
            if(win) return player;
        }

        // anti-diagonal
        if(row + col == n - 1){
            win = true;
            for(int i = 0; i < n; i++){
                if(board[i][n - i - 1] != move){
                    win = false;
                    break;
                }
            }
            if(win) return player;
        }

        return 0;

    }

    public boolean draw(){
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                if(board[i][j] == 0) return false;
            }
        }
        return true;
    }

    public void printBoard(){
        for(int i=0; i<n; i++){
            for(int j=0; j<n; j++){
                System.out.print("|" + board[i][j] + "|");
            }
            System.out.println();
        }
    }

    public void start(){
        System.out.println("Game has begun!");
        for(int[] b: board) Arrays.fill(b, 0);
        printBoard();

        Scanner sc= new Scanner(System.in);

        while(true){
            System.out.println("Please enter row and col");
            int row = sc.nextInt();
            int col = sc.nextInt();

            int result = move(row, col, player);
            if(result == 1){
                System.out.println("Player 1 wins!!");
                break;
            }
            else if(result == 2){
                System.out.println("Player 2 wins!!");
                break;
            }
            else if(draw()){
                System.out.println("Draw ;)");
                break;
            }

            player = player == 1 ? 2 : 1;

            printBoard();
        }

        System.out.println("Game has ended!");
    }
}
