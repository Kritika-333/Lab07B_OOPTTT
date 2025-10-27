import javax.swing.*;  // ✅ needed for JFrame, JLabel, JPanel, etc.
import java.awt.*;      // ✅ needed for BorderLayout, GridLayout

public class TicTacToeFrame extends JFrame {
    private TicTacToeGame game;
    private JLabel status;

    public TicTacToeFrame() {
        super("Tic Tac Toe");

        status = new JLabel("Player X's turn", JLabel.CENTER);
        game = new TicTacToeGame(this);

        JPanel grid = new JPanel(new GridLayout(3, 3));
        for (int r = 0; r < 3; r++)
            for (int c = 0; c < 3; c++)
                grid.add(game.getTile(r, c));

        add(status, BorderLayout.NORTH);
        add(grid, BorderLayout.CENTER);

        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    public void updateStatus(String text) {
        status.setText(text);
    }
}
