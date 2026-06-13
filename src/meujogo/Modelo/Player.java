package meujogo.Modelo;

import java.awt.Image;
import java.awt.event.KeyEvent;
import javax.swing.ImageIcon;

public class Player {

    private double x, y;
    private int dx;
    private double dy;

    private boolean esquerda;
    private boolean direita;

    // noChao é controlado externamente por pousar() e internamente pelo chão fixo
    private boolean noChao;
    private final double GRAVIDADE = 0.15;

    private Image imagem;
    private int altura, largura;

    private int hitLargura = 60;
    private int hitAltura = 80;
    private int hitOffsetX = (150 - 60) / 2; // 45
    private int hitOffsetY = (150 - 80) / 2; // 35

    public Player() {
        this.x = 100;
        this.y = 100;
    }

    public void pousar(int yChao) {
        y = yChao;
        dy = 0;
        noChao = true;
    }

    public void load() {
        ImageIcon referencia = new ImageIcon("ress/Arvore00.png"); // '/' funciona em todos os SOs
        imagem = referencia.getImage();

        altura = imagem.getHeight(null);
        largura = imagem.getWidth(null);

        // Fallback caso a imagem não carregue corretamente
        if (altura <= 0) {
            altura = 150;
        }
        if (largura <= 0) {
            largura = 150;
        }
        altura = 80;  // adiciona essa linha
        largura = 60; // adiciona essa linha
    }

    public void update() {

        dx = 0;

        if (esquerda) {
            dx -= 3;
        }

        if (direita) {
            dx += 3;
        }

        dy += GRAVIDADE;

        x += dx;
        y += dy;

        if (y >= 450) {
            y = 450;
            dy = 0;
            noChao = true;
        } else {
            noChao = false;
        }

        // Wrap horizontal (sai de um lado, entra pelo outro)
        if (x > 725) {
            x = -90;
        }
        if (x < -90) {
            x = 725;
        }
    }

    public void keyPressed(KeyEvent tecla) {
        int codigo = tecla.getKeyCode();

        switch (codigo) {
            case KeyEvent.VK_SPACE:
            case KeyEvent.VK_W:
                if (noChao) {
                    dy = -6.8;
                }
                break;
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                esquerda = true;
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                direita = true;
                break;
        }
    }

    public void keyRelease(KeyEvent tecla) {
        int codigo = tecla.getKeyCode();

        switch (codigo) {
            case KeyEvent.VK_LEFT:
            case KeyEvent.VK_A:
                esquerda = false;
                break;
            case KeyEvent.VK_RIGHT:
            case KeyEvent.VK_D:
                direita = false;
                break;
        }
    }

    public int getX() {
        return (int) x;
    }

    public int getY() {
        return (int) y;
    }

    public Image getImagem() {
        return imagem;
    }

    public double getDy() {
        return dy;
    }

    // Agora usa os campos reais carregados da imagem
    public int getAltura() {
        return altura;
    }

    public int getLargura() {
        return largura;
    }

    public int getHitX() {
        return (int) x + hitOffsetX;
    }

    public int getHitY() {
        return (int) y + hitOffsetY;
    }

    public int getHitLargura() {
        return hitLargura;
    }

    public int getHitAltura() {
        return hitAltura;
    }

    public int getHitOffsetY() {
        return hitOffsetY;
    }
}
