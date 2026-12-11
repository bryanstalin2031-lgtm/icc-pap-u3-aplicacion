import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.Polygon;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.Timer;

public class Ventana extends JFrame {

    private final Pista pista;
    private final JPanel lienzo;

    private final JLabel estado;
    private static final int IZQ = 65;
    private static final int ALTO = 55;
    private Point mouse;

    public Ventana(Pista pista) {
        super("Carrera de Hilos ");
        this.pista = pista;
        estado = new JLabel();
        lienzo = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                dibujar(g, pista.vista());
            }
        };

        lienzo.setBackground(Color.WHITE);
        lienzo.setPreferredSize(new Dimension(IZQ + pista.meta() + 65, 300));

        lienzo.addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                mouse = e.getPoint();
            }
        });

        lienzo.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseExited(MouseEvent e) {
                mouse = null;
                pista.acelerar(null);
            }

            @Override
            public void mousePressed(MouseEvent e) {
                String cSeleccionado = corredorCoor(pista.vista(), e.getPoint());
                if (cSeleccionado != null) {
                    pista.pausar(cSeleccionado);
                }
            }

        });

        add(new JScrollPane(lienzo), BorderLayout.CENTER);

        JPanel controles = new JPanel();
        for (String nombre : new String[] { "A", "B" }) {
            JButton btnClonar = new JButton("Clonar " + nombre);
            btnClonar.addActionListener(e -> {
                pista.clonar(nombre);
            });
            controles.add(btnClonar);
        }
        controles.add(estado);
        // FRAME -> CONTROLES
        add(controles, BorderLayout.SOUTH);

        Timer refresco = new Timer(30, null);
        refresco.addActionListener(e -> {
            Pista.Vista vista = pista.vista();
            actualizarMouse(vista);

            int altura = Math.max(300, 45 + vista.corredores().size() * ALTO);
            if (lienzo.getPreferredSize().height != altura) {
                lienzo.setPreferredSize(new Dimension(IZQ + pista.meta() + 65, altura));
                lienzo.revalidate();
            }
            lienzo.repaint();

            if (vista.ganador() != null) {
                estado.setText("Ganador: " + vista.ganador());
                refresco.stop();

            }
        });

        refresco.start();

        JButton btnReiniciar = new JButton("Reiniciar");
        btnReiniciar.addActionListener(e -> {
            pista.reiniciar();
            estado.setText("En carrera..");
            refresco.start();
            lienzo.repaint();
        });
        controles.add(btnReiniciar);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.addActionListener(e -> {
            pista.eliminarAleatorio();
        });
        controles.add(btnEliminar);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);

    }

    private void dibujar(Graphics g, Pista.Vista vista) {
        int metaX = IZQ + pista.meta();
        g.setColor(Color.BLACK);
        g.drawString("META", metaX - 15, 18);
        g.setColor(Color.LIGHT_GRAY);
        g.drawLine(metaX, 25, metaX, lienzo.getHeight());

        int y = 35;
        for (Pista.Estado c : vista.corredores()) {
            g.setColor(Color.DARK_GRAY);
            g.drawString(c.nombre(), 8, y + 19);

            g.setColor(Color.LIGHT_GRAY);
            g.drawLine(IZQ, y + 35, metaX, y + 35);

            g.setColor(c.color());
            g.fillPolygon(crearRombo(IZQ + c.x(), y, Pista.LADO));

            y += ALTO;

        }
    }

    private void actualizarMouse(Pista.Vista vista) {
        String seleccionado = null;
        int y = 35;
        for (Pista.Estado c : vista.corredores()) {
            Polygon rombo = crearRombo(IZQ + c.x(), y, Pista.LADO);
            if (mouse != null && rombo.contains(mouse)) {
                seleccionado = c.nombre();
            }

            y += ALTO;
        }
        pista.acelerar(corredorCoor(vista, mouse));
    }

    private String corredorCoor(Pista.Vista vista, Point punto) {
        if (punto == null) {
            return null;
        }
        int y = 35;
        for (Pista.Estado c : vista.corredores()) {
            Polygon rombo = crearRombo(IZQ + c.x(), y, Pista.LADO);
            if(rombo.contains(punto)){
                return c.nombre();
            }
            y += ALTO;
        }
        return null;
    }

    private Polygon crearRombo(int x, int y, int lado) {
        int[] pX = { x + lado / 2, x + lado, x + lado / 2, x };
        int[] pY = { y, y + lado / 2, y + lado, y + lado / 2 };
        return new Polygon(pX, pY, 4);
    }

}
