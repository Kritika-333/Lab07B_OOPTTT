import javax.swing.*;
public class TicTacToeTile extends JButton {
    private int row,col; private char symbol=' ';
    public TicTacToeTile(int r,int c,TicTacToeGame g){
        row=r; col=c; setFont(getFont().deriveFont(36f));
        addActionListener(e->g.move(row,col));
    }
    public char getSymbol(){return symbol;}
    public void setSymbol(char s){symbol=s; setText(String.valueOf(s));}
}