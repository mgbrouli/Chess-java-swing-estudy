import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ChessBoardSwing {
    private static final int LARGURA_CANVAS = 500;
    private static final int ALTURA_CANVAS = 500;
    private static final int TAMANHO_CELULA = LARGURA_CANVAS / 8;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Tabuleiro de xadrez em java e Swing");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            BoardPanel boardPanel = new BoardPanel();
            frame.add(boardPanel);

            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

        });
    }

    private static class BoardPanel extends JPanel {

        private Piece[][] logicalBoard = new Piece[8][8];
        private int selectedRow = -1;
        private int selectedCol = -1;

        public BoardPanel() {

            setPreferredSize(new Dimension(LARGURA_CANVAS, ALTURA_CANVAS));

            addMouseListener(new MouseAdapter() {

                @Override
                public void mouseClicked(MouseEvent e) {
                    handleClick(e.getX(), e.getY());

                }

            });
            initializePieces();
        }

        private void initializePieces() {

            for (int c = 0; c < 8; c++) {
                logicalBoard[1][c] = new Piece(Piece.Type.PAWN, Piece.Color.BLACK, 1, c);
                logicalBoard[6][c] = new Piece(Piece.Type.PAWN, Piece.Color.WHITE, 6, c);
            }

            initializeBackRank(0, Piece.Color.BLACK);
            initializeBackRank(7, Piece.Color.WHITE);
        }

        private void initializeBackRank(int r, Piece.Color color) {
            logicalBoard[r][0] = new Piece(Piece.Type.ROOK, color, r, 0);
            logicalBoard[r][7] = new Piece(Piece.Type.ROOK, color, r, 7);

            logicalBoard[r][1] = new Piece(Piece.Type.KNIGHT, color, r, 1);
            logicalBoard[r][6] = new Piece(Piece.Type.KNIGHT, color, r, 6);

            logicalBoard[r][2] = new Piece(Piece.Type.BISHOP, color, r, 2);
            logicalBoard[r][5] = new Piece(Piece.Type.BISHOP, color, r, 5);

            logicalBoard[r][3] = new Piece(Piece.Type.QUEEN, color, r, 3);
            logicalBoard[r][4] = new Piece(Piece.Type.KING, color, r, 4);

        }

        @Override
        public void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2d = (Graphics2D) g;

            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            for (int linha = 0; linha < 8; linha++) {
                for (int coluna = 0; coluna < 8; coluna++) {

                    int x = coluna * TAMANHO_CELULA;
                    int y = linha * TAMANHO_CELULA;

                    if ((linha + coluna) % 2 == 0) {
                        g2d.setColor(Color.GRAY);
                    } else {
                        g2d.setColor(Color.WHITE);
                    }

                    if (linha == selectedRow && coluna == selectedCol) {
                        g2d.setColor(Color.CYAN);
                    }

                    g2d.fillRect(x, y, TAMANHO_CELULA, TAMANHO_CELULA);

                    g2d.setColor(Color.DARK_GRAY);
                    g2d.drawRect(x, y, TAMANHO_CELULA, TAMANHO_CELULA);
                }
            }

            for (int linha = 0; linha < 8; linha++) {
                for (int coluna = 0; coluna < 8; coluna++) {

                    Piece piece = logicalBoard[linha][coluna];

                    if (piece != null) {
                        int x = coluna * TAMANHO_CELULA;
                        int y = linha * TAMANHO_CELULA;

                        int radius = TAMANHO_CELULA / 3;
                        int centerX = x + TAMANHO_CELULA / 2;
                        int centerY = y + TAMANHO_CELULA / 2;

                        if (piece.getColor() == Piece.Color.WHITE) {
                            g2d.setColor(Color.WHITE);
                            g2d.fillOval(centerX - radius, centerY - radius, radius * 2, radius * 2);
                            g2d.setColor(Color.BLACK);
                            g2d.drawOval(centerX - radius, centerY - radius, radius * 2, radius * 2);

                        } else {
                            g2d.setColor(Color.BLACK);
                            g2d.fillOval(centerX - radius, centerY - radius, radius * 2, radius * 2);
                            g2d.setColor(Color.WHITE);
                            g2d.drawOval(centerX - radius, centerY - radius, radius * 2, radius * 2);
                        }

                        g2d.setFont(new Font("SansSerif", Font.BOLD, radius));

                        String label = piece.getType().toString().substring(0, 1);
                        if (piece.getType() == Piece.Type.KNIGHT) {
                            label = "N";
                        }

                        if (piece.getColor() == Piece.Color.WHITE) {
                            g2d.setColor(Color.BLACK);
                        } else {
                            g2d.setColor(Color.WHITE);
                        }

                        g2d.drawString(label, centerX - (radius / 3), centerY + (radius / 3));

                    }

                }
            }
        }

        private void handleClick(int mouseX, int mouseY) {

            int colunaClicada = mouseX / TAMANHO_CELULA;
            int linhaClicada = mouseY / TAMANHO_CELULA;

            if (linhaClicada < 0 || linhaClicada > 7 || colunaClicada < 0 || colunaClicada > 7) {
        System.out.println("Clique fora do tabuleiro.");
        return; 
    }

            if (selectedRow == -1) {
                Piece clickedPiece = logicalBoard[linhaClicada][colunaClicada];

                if (clickedPiece != null) {
                    selectedRow = linhaClicada;
                    selectedCol = colunaClicada;
                    System.out.println("Peça selecionada: " + clickedPiece.getType() + " em  [" + linhaClicada + ","
                            + colunaClicada + "]");
                } else {
                    System.out.println("Célica vazia clicada. Nenhuma peça selecionada");
                }
            } else {
                int startR = selectedRow;
                int startC = selectedCol;
                int endR = linhaClicada;
                int endC = colunaClicada;

                if (startR == endR && startC == endC) {
                    System.out.println("Seleção desmarcada");
                } else {
                    Piece pieceToMove = logicalBoard[startR][startC];

                    if (pieceToMove != null &&
                            pieceToMove.isLegalMove(startR, startC, endR, endC, logicalBoard)) {
                        Piece targetPiece = logicalBoard[endR][endC];

                        if (targetPiece != null) {
                            System.out.println("Captura efetuada em: [" + endR + ", " + endC + "]");
                        }

                        logicalBoard[endR][endC] = pieceToMove;
                        logicalBoard[startR][startC] = null;
                        System.out.println("Movimento efetuado: de [" + startR + ", " + startC + "] para [" + endR
                                + ", " + endC + "]");
                    } else {
                        System.out.println("Movimento ILEGAL: de [" + startR + ", " + startC + "] para [" + endR + ", "
                                + endC + "]");
                    }
                }

                selectedRow = -1;
                selectedCol = -1;
            }

            repaint();
        }
    }
}
