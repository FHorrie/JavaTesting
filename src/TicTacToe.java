import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class TicTacToe {

    // Constants
    static final int BoardWidth = 600;
    static final int BoardHeight = 600;
    static final int TextPanelHeight = 30;
    static final int GridSize = 3;

    static final String FontType = "Arial";

    // Player symbols | Can be any symbol!
    static final String Player1Symbol = "X"; 
    static final String Player2Symbol = "O";
    static final Color Player1Color = new Color(75,75,255); 
    static final Color Player2Color = new Color(255,75,75);

    static final Color WinnerTextColor = new Color(218,165,32);
    static final Color WinnerBackgroundColor = Color.GRAY;

    // Members
    static boolean m_Player2Active = false;
    static boolean m_GameOver = false;

    final JFrame m_Frame = new JFrame("\"Tic-Tac-Toe\" by Beir");
    final JLabel m_TextLabel = new JLabel();
    final JPanel m_TextPanel = new JPanel();

    final JPanel m_BoardPanel = new JPanel();
    final JButton[][] m_BoardTiles = new JButton[GridSize][GridSize];

    TicTacToe() {
        m_Frame.setVisible(true);
        m_Frame.setSize(BoardWidth, BoardHeight + TextPanelHeight);
        m_Frame.setLocationRelativeTo(null);
        m_Frame.setResizable(false);
        m_Frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        m_Frame.setLayout(new BorderLayout());

        // Set colors of text label
        m_TextLabel.setBackground(Color.DARK_GRAY);
        m_TextLabel.setForeground(Color.white);
        // Pick any font here ("Arial" is default)
        m_TextLabel.setFont(new Font(FontType, Font.BOLD, TextPanelHeight));
        m_TextLabel.setHorizontalAlignment(JLabel.CENTER);
        m_TextLabel.setText("Tic-Tac-Toe!");
        m_TextLabel.setOpaque(true);
        m_TextPanel.setLayout(new BorderLayout());
        m_TextPanel.add(m_TextLabel);
        // Line up textpanel with top of screen
        m_Frame.add(m_TextPanel, BorderLayout.NORTH);

        m_BoardPanel.setLayout(new GridLayout(GridSize, GridSize));
        m_BoardPanel.setBackground(Color.DARK_GRAY);
        m_Frame.add(m_BoardPanel);

        for (int row = 0; row < GridSize; ++row)
        {
            for (int column = 0; column < GridSize; ++column)
            {
                JButton tile = new JButton();

                tile.setBackground(Color.DARK_GRAY);
                tile.setForeground(Color.WHITE);
                tile.setFont(new Font(FontType, Font.BOLD, 120));
                tile.setFocusable(false);
                //tile.setText(Player2Active ? Player2Symbol : Player1Symbol);

                tile.addActionListener(new ActionListener() 
                {
                    public void actionPerformed(ActionEvent evnt) 
                    {
                        // Don't do anything when the game has ended!
                        if(m_GameOver) return;

                        JButton tile = (JButton)evnt.getSource();
                        
                        // Prevent tile overwriting
                        if(tile.getText().isEmpty() == false) return;
                        
                        tile.setForeground(m_Player2Active ? Player2Color : Player1Color);
                        tile.setText(m_Player2Active ? Player2Symbol : Player1Symbol);

                        // "checkWinner" can change the value of "m_GameOver"
                        // we need to do an additional return check
                        checkWinner();
                        if(m_GameOver) 
                        {
                            m_TextLabel.setText((m_Player2Active ? Player2Symbol : Player1Symbol) + " is the winner!");
                            return;
                        }
                        m_Player2Active = !m_Player2Active;
                        m_TextLabel.setText((m_Player2Active ? Player2Symbol : Player1Symbol) + "'s turn");
                    }
                });
                
                m_BoardTiles[row][column] = tile;
                m_BoardPanel.add(tile);
            }
        }
    }

    void checkWinner() {
        // Check horizontal values
        for (int row = 0; row < GridSize; ++row)
        {
            final String tileTextL = m_BoardTiles[row][0].getText();
            final String tileTextM = m_BoardTiles[row][1].getText();
            final String tileTextR = m_BoardTiles[row][2].getText();
            
            if(tileTextL.isEmpty() || tileTextM.isEmpty() || tileTextR.isEmpty()) 
            {
                continue;
            }

            if(tileTextL == tileTextM
                && tileTextL == tileTextR)
            {
                for(int i = 0; i < GridSize ; ++i)
                {
                    setWinnerTile(m_BoardTiles[row][i]);
                }
                m_GameOver = true;
                return;
            }
        }
        // Check vertical values
        for (int column = 0; column < GridSize; ++column)
        {
            final String tileTextT = m_BoardTiles[0][column].getText();
            final String tileTextM = m_BoardTiles[1][column].getText();
            final String tileTextB = m_BoardTiles[2][column].getText();

            if(tileTextT.isEmpty() || tileTextM.isEmpty() || tileTextB.isEmpty()) 
            {
                continue;
            }

            if(tileTextT == tileTextM
                && tileTextT == tileTextB)
            {
                for(int i = 0; i < GridSize ; ++i)
                {
                    setWinnerTile(m_BoardTiles[i][column]);
                }
                m_GameOver = true;
                return;
            }
        }

        // Check diagonal values from Top left to Bottom right
        String selectedSymbol = "";
        int counter = 0;

        for (int i = 0; i < GridSize; ++i)
        {
            final String tileText = m_BoardTiles[i][i].getText();

            if(selectedSymbol.isEmpty() && tileText.isEmpty() == false)
            {
                selectedSymbol = tileText;
            }

            if(selectedSymbol.isEmpty() || tileText != selectedSymbol) 
            {
                break;
            }

            ++counter;

            if(counter == GridSize)
            {
                for (int j = 0; j < GridSize; ++j)
                {
                    setWinnerTile(m_BoardTiles[j][j]);
                }
                m_GameOver = true;
                return;
            }
        }

        // Check diagonal values from Top right to Bottom left
        selectedSymbol = "";
        counter = 0;

        for (int i = 0; i < GridSize; ++i)
        {
            final String tileText = m_BoardTiles[(GridSize - 1) - i][i].getText();

            if(selectedSymbol.isEmpty() && tileText.isEmpty() == false)
            {
                selectedSymbol = tileText;
            }

            if(selectedSymbol.isEmpty() || tileText != selectedSymbol) 
            {
                break;
            }

            ++counter;

            if(counter == GridSize)
            {
                for (int j = 0; j < GridSize; ++j)
                {
                    setWinnerTile(m_BoardTiles[(GridSize - 1) - j][j]);
                }
                m_GameOver = true;
                return;
            }
        }
    }

    void setWinnerTile(JButton tile) {
        tile.setForeground(WinnerTextColor);
        tile.setBackground(WinnerBackgroundColor); 
    }
}
