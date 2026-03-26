import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JuegoCancha extends JPanel implements KeyListener {

    // Jugador principal
    int jugadorX = 100;
    int jugadorY = 100;
    int tamañoJugador = 40;

    // NPC
    int npcX = 400;
    int npcY = 250;
    int tamañoNPC = 40;

    public JuegoCancha() {
        JFrame ventana = new JFrame("Juego Futbol");
        ventana.setSize(800, 500);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.add(this);
        ventana.setVisible(true);

        ventana.addKeyListener(this);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        // Fondo de la cancha
        g2.setColor(new Color(30, 150, 30));
        g2.fillRect(0, 0, getWidth(), getHeight());

        // Líneas de la cancha
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(3));

        // Línea central
        g2.drawLine(getWidth()/2, 0, getWidth()/2, getHeight());

        // Círculo central
        g2.drawOval(getWidth()/2 - 60, getHeight()/2 - 60, 120, 120);

        // Áreas
        g2.drawRect(0, getHeight()/2 - 100, 100, 200);
        g2.drawRect(getWidth()-100, getHeight()/2 - 100, 100, 200);

        // Jugador principal (rojo y grande)
        g2.setColor(Color.RED);
        g2.fillOval(jugadorX, jugadorY, tamañoJugador, tamañoJugador);

        // NPC (azul)
        g2.setColor(Color.BLUE);
        g2.fillOval(npcX, npcY, tamañoNPC, tamañoNPC);

        // Coordenadas del jugador
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString("Jugador X: " + jugadorX + " Y: " + jugadorY, 20, 20);
    }

    @Override
    public void keyPressed(KeyEvent e) {

        int velocidad = 10;

        if (e.getKeyCode() == KeyEvent.VK_UP) {
            jugadorY -= velocidad;
        }

        if (e.getKeyCode() == KeyEvent.VK_DOWN) {
            jugadorY += velocidad;
        }

        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            jugadorX -= velocidad;
        }

        if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            jugadorX += velocidad;
        }

        repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        new JuegoCancha();
    }
}