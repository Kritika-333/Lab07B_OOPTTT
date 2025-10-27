import javax.swing.JOptionPane;

public class TicTacToeGame {
    private TicTacToeBoard board = new TicTacToeBoard();
    private char current = 'X';
    private TicTacToeFrame frame; // reference to update label

    public TicTacToeGame(TicTacToeFrame frame) {
        this.frame = frame;
    }

    public TicTacToeTile getTile(int r, int c) {
        return board.getTile(r, c, this);
    }

    public void move(int r, int c) {
        if (board.place(r, c, current)) {
            if (board.isWin(current)) {
                JOptionPane.showMessageDialog(null, "Player " + current + " wins!");
                board.reset();
            } else if (board.isTie()) {
                JOptionPane.showMessageDialog(null, "It's a tie!");
                board.reset();
            } else {
                current = (current == 'X') ? 'O' : 'X';
            }
            frame.updateStatus("Player " + current + "'s turn");
        }
    }
}
