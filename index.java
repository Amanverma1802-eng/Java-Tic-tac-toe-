import java.util.*;
class index{
  public static void main(String[] args){
    char[][] board=new char[3][3];
    for(int row=0;row<3;row++){
      for(int col=0;col<3;col++){
        board[row][col]=' ';
      }
    }
    char player='X';
    boolean gameover=false;
    Scanner sc=new Scanner(System.in);
    while(!gameover){
      System.out.println("Current board:");
      for(int row=0;row<3;row++){
        for(int col=0;col<3;col++){
          System.out.print(board[row][col]);
          if(col<2) System.out.print("|");
        }
        System.out.println();
        if(row<2) System.out.println("-----");
      }
      System.out.println("Player "+player+", enter your move (row and column): ");
      int row=sc.nextInt();
      int col=sc.nextInt();
      if(row<0 || row>2 || col<0 || col>2 || board[row][col]!=' '){
        System.out.println("Invalid move. Try again.");
        continue;
      }
      board[row][col]=player;
      
      for(int i=0;i<3;i++){
        if(board[i][0]==player && board[i][1]==player && board[i][2]==player){
          gameover=true;
        }
        if(board[0][i]==player && board[1][i]==player && board[2][i]==player){
          gameover=true;
        }
      }
      if(board[0][0]==player && board[1][1]==player && board[2][2]==player){
        gameover=true;
      }
      if(board[0][2]==player && board[1][1]==player && board[2][0]==player){
        gameover=true;
      }
      if(gameover){
        System.out.println("Player "+player+" wins!");
      }else{
        boolean draw=true;
        for(int r=0;r<3;r++){
          for(int c=0;c<3;c++){
            if(board[r][c]==' '){
              draw=false;
            }
          }
        }
        if(draw){
          System.out.println("It's a draw!");
          gameover=true;
        }else{
          player=(player=='X')?'O':'X';
        }
      }
    }





  }
}




























