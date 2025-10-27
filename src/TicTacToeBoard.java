public class TicTacToeBoard {
    private TicTacToeTile[][] tiles = new TicTacToeTile[3][3];

    public TicTacToeTile getTile(int r, int c, TicTacToeGame g) {
        if (tiles[r][c] == null)
            tiles[r][c] = new TicTacToeTile(r, c, g);
        return tiles[r][c];
    }

    public boolean place(int r, int c, char s) {
        if (tiles[r][c].getSymbol() == ' ') {
            tiles[r][c].setSymbol(s);
            return true;
        }
        return false;
    }

    public boolean isWin(char s) {
        // Check rows and columns
        for (int i = 0; i < 3; i++) {
            if (tiles[i][0].getSymbol() == s && tiles[i][1].getSymbol() == s && tiles[i][2].getSymbol() == s)
                return true;
            if (tiles[0][i].getSymbol() == s && tiles[1][i].getSymbol() == s && tiles[2][i].getSymbol() == s)
                return true;
        }

        // Check diagonals
        if (tiles[0][0].getSymbol() == s && tiles[1][1].getSymbol() == s && tiles[2][2].getSymbol() == s)
            return true;
        if (tiles[0][2].getSymbol() == s && tiles[1][1].getSymbol() == s && tiles[2][0].getSymbol() == s)
            return true;

        return false;
    }

    public boolean isTie() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                if (tiles[r][c].getSymbol() == ' ')
                    return false;
        return true;
    }

    public void reset() {
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                if (tiles[r][c] != null)
                    tiles[r][c].setSymbol(' ');
    }
}
