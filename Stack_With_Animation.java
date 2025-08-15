

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class  Stack_With_Animation extends JFrame {
    private int[] stack;
    private int top;
    private final int STACK_SIZE = 10;
    private final int BLOCK_HEIGHT = 50;
    private final int BLOCK_WIDTH = 150;
    private final int X_POS = 100;
    private int animY = -BLOCK_HEIGHT;
    private int popY = 0;
    private boolean animatingPush = false;
    private boolean animatingPop = false;
    private int pushValue = 0;
    private int popValue = 0;

    public Stack_With_Animation() {
        stack = new int[STACK_SIZE];
        top = 0; // top starts at 0

        setTitle("Animated Stack Implementation (Array)");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setBackground(Color.BLACK);

        StackPanel panel = new StackPanel();
        add(panel, BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton pushBtn = new JButton("Push");
        JButton popBtn = new JButton("Pop");
        JButton peekBtn = new JButton("Peek");
        JButton clearBtn = new JButton("Clear");

        pushBtn.addActionListener(e -> pushAction(panel));
        popBtn.addActionListener(e -> popAction(panel));
        peekBtn.addActionListener(e -> peekAction());
        clearBtn.addActionListener(e -> clearAction(panel));

        btnPanel.add(pushBtn);
        btnPanel.add(popBtn);
        btnPanel.add(peekBtn);
        btnPanel.add(clearBtn);

        add(btnPanel, BorderLayout.SOUTH);
    }

    private void pushAction(StackPanel panel) {
        if (top >= STACK_SIZE) {
            JOptionPane.showMessageDialog(this, "Stack Overflow!");
            return;
        }
        try {
            String input = JOptionPane.showInputDialog("Enter value to push:");
            if (input != null) {
                pushValue = Integer.parseInt(input);
                animY = -BLOCK_HEIGHT;
                animatingPush = true;

                Timer timer = new Timer(10, new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        animY += 10;
                        if (animY >= panel.getHeight() - ((top + 1) * BLOCK_HEIGHT) - 50) {
                            ((Timer) e.getSource()).stop();
                            stack[top] = pushValue;
                            top++;
                            animatingPush = false;
                        }
                        panel.repaint();
                    }
                });
                timer.start();
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    private void popAction(StackPanel panel) {
        if (top <= 0) {
            JOptionPane.showMessageDialog(this, "Stack Underflow!");
            return;
        }
        top--;
        popValue = stack[top];
        popY = panel.getHeight() - ((top + 1) * BLOCK_HEIGHT) - 50;
        animatingPop = true;

        Timer timer = new Timer(10, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                popY -= 10;
                if (popY <= -BLOCK_HEIGHT) {
                    ((Timer) e.getSource()).stop();
                    animatingPop = false;
                }
                panel.repaint();
            }
        });
        timer.start();
    }

    private void peekAction() {
        if (top <= 0) {
            JOptionPane.showMessageDialog(this, "Stack is empty!");
        } else {
            JOptionPane.showMessageDialog(this, "Top element: " + stack[top - 1]);
        }
    }

    private void clearAction(StackPanel panel) {
        top = 0;
        animatingPush = false;
        animatingPop = false;
        panel.repaint();
    }

    class StackPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            setBackground(Color.BLACK);

            Graphics2D g2d = (Graphics2D) g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Draw current stack
            for (int i = 0; i < top; i++) {
                int y = getHeight() - ((i + 1) * BLOCK_HEIGHT) - 50;
                drawBlock(g2d, stack[i], X_POS, y);
            }

            // Push animation block
            if (animatingPush) {
                drawBlock(g2d, pushValue, X_POS, animY);
            }

            // Pop animation block
            if (animatingPop) {
                drawBlock(g2d, popValue, X_POS, popY);
            }

            // Stack boundary
            g2d.setColor(Color.WHITE);
            g2d.drawRect(X_POS - 5, getHeight() - (STACK_SIZE * BLOCK_HEIGHT) - 50, BLOCK_WIDTH + 10, STACK_SIZE * BLOCK_HEIGHT);
        }

        private void drawBlock(Graphics2D g2d, int value, int x, int y) {
            GradientPaint gp = new GradientPaint(x, y, randomColor(), x + BLOCK_WIDTH, y + BLOCK_HEIGHT, randomColor());
            g2d.setPaint(gp);
            g2d.fillRoundRect(x, y, BLOCK_WIDTH, BLOCK_HEIGHT, 15, 15);

            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("Arial", Font.BOLD, 18));
            FontMetrics fm = g2d.getFontMetrics();
            int textWidth = fm.stringWidth(String.valueOf(value));
            g2d.drawString(String.valueOf(value), x + (BLOCK_WIDTH - textWidth) / 2, y + (BLOCK_HEIGHT + fm.getAscent()) / 2 - 4);
        }

        private Color randomColor() {
            return new Color((int) (Math.random() * 200), (int) (Math.random() * 200), (int) (Math.random() * 200));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Stack_With_Animation().setVisible(true);
        });
    }
}