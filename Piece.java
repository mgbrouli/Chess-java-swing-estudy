public class Piece {

    public static enum Type{ KING, QUEEN, ROOK, BISHOP, KNIGHT, PAWN}
    public static enum Color{WHITE, BLACK}

    private final Type type;
    private final Color color;


    private int col;
    private int row;


    public Piece(Type type, Color color, int row, int col){
        this.type = type;
        this.color = color;
        this.row = row;
        this.col = col;
    }

    //---Getters----

    public Type getType(){
        return this.type;
    }
    public Color getColor(){
        return this.color;
    }
    public int getRow(){
        return this.row;
    }

    public int getCol(){
        return this.col;
    }

    //---Setters----

    public void setPosition(int newRow, int newCol){
        this.row = newRow;
        this.col = newCol;
    }

    public boolean isLegalMove(int startR, int startC, int endR ,int endC, Piece[][] board){
        if(startR == endR && startC == endC){
            return false;
        }

        Piece targetPiece = board[endR][endC];
        if(targetPiece != null && targetPiece.getColor() == this.color){
            return false;
        }


        switch (this.type) {
            case PAWN:
                return isLegalPawnMove(startR, startC, endR, endC, board);
                
        
            default:
                return false;
                
        }
    }

    private boolean isLegalPawnMove(int startR, int startC, int endR ,int endC, Piece[][] board){

        int direction = (this.color == Color.WHITE) ? -1 : 1;
        int rowChange = endR - startR;
        int colChange = Math.abs(endC - startC);

        Piece targetPiece = board[endR][endC];

        if(colChange == 0){
            if(targetPiece != null){
                return false;
            }

            if(rowChange == direction){
                return true;
            }

            if(rowChange == 2 * direction){
                boolean onStartinRow = (this.color == Color.WHITE && startR == 6) ||
                (this.color == Color.BLACK && startR == 1);


                int intermediateR = startR + direction;

                return onStartinRow && board[intermediateR][startC] == null;

            }
            return false;
        }

        if(colChange ==1 && (colChange ==1)){
            return targetPiece != null;
        }
        return false;
    }
}
