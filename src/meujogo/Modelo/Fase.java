package meujogo.Modelo;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.Timer;

public class Fase extends JPanel implements ActionListener {

    private Image fundo;
    private Player player;
    private Timer timer;
    private Plataforma[] plataforma;

    public Fase() {
        setFocusable(true);
        setDoubleBuffered(true);

        ImageIcon referencia = new ImageIcon("ress/FundoAzul.png");
        fundo = referencia.getImage();

        player = new Player();
        player.load();

        plataforma = new Plataforma[]{
            // --- imagem ---
            new Plataforma(60, 400, // posição X, Y da imagem
            300, 50, // largura, altura da imagem
            // --- hitbox ---
            180, 420, // posição X, Y do hitbox (ajuste como quiser)
            70, 10, // largura, altura do hitbox (ajuste como quiser)
            // --- recorte da spritesheet ---
            100, 250,
            700, 350,
            "ress/TerraGrande.png"),
            new Plataforma(250, 300,
            300, 50,
            370, 320,
            70, 10,
            100, 250,
            700, 350, "ress/TerraGrande.png")
        };

        addKeyListener(new TecladoAdapter());

        timer = new Timer(8, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D graficos = (Graphics2D) g; // declara primeiro

        graficos.drawImage(fundo, 0, 0, this);

        for (Plataforma p : plataforma) {
            graficos.drawImage(p.getImagem(),
                    p.getX(), p.getY(),
                    p.getX() + p.getLargura(),
                    p.getY() + p.getAltura(),
                    p.getSx1(), p.getSy1(),
                    p.getSx2(), p.getSy2(),
                    this);

            // DEBUG — hitbox em vermelho
            graficos.setColor(java.awt.Color.RED);
            graficos.drawRect(
                    p.getHitX(),
                    p.getHitY(),
                    p.getHitLargura(),
                    p.getHitAltura()
            );
        }

        graficos.drawImage(
                player.getImagem(),
                player.getX(),
                player.getY(),
                150,
                150,
                this
        );

        // DEBUG — hitbox do player em azul
        graficos.setColor(java.awt.Color.BLUE);
        graficos.drawRect(
                player.getHitX(),
                player.getHitY(),
                player.getHitLargura(),
                player.getHitAltura()
        );
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        player.update();
        for (Plataforma p : plataforma) {
            ColisaoHelper.verificarPouso(player, p);
        }
        repaint();
    }

    private class TecladoAdapter extends KeyAdapter {

        @Override
        public void keyPressed(KeyEvent e) {
            player.keyPressed(e);
        }

        @Override
        public void keyReleased(KeyEvent e) {
            player.keyRelease(e);
        }
    }
}
