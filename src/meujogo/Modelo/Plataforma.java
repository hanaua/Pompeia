package meujogo.Modelo;

import java.awt.Image;
import java.awt.Rectangle;
import javax.swing.ImageIcon;

public class Plataforma {

    private Image imagem;

    // Posição e tamanho da IMAGEM (onde ela é desenhada)
    private int imgX, imgY, imgLargura, imgAltura;

    // Posição e tamanho do HITBOX (onde a colisão acontece)
    private int hitX, hitY, hitLargura, hitAltura;

    private int sx1, sy1, sx2, sy2;

    public Plataforma(
            int imgX, int imgY,
            int imgLargura, int imgAltura,
            int hitX, int hitY,
            int hitLargura, int hitAltura,
            int sx1, int sy1,
            int sx2, int sy2,
            String caminhoImagem) {

        this.imgX = imgX;
        this.imgY = imgY;
        this.imgLargura = imgLargura;
        this.imgAltura = imgAltura;

        this.hitX = hitX;
        this.hitY = hitY;
        this.hitLargura = hitLargura;
        this.hitAltura = hitAltura;

        this.sx1 = sx1;
        this.sy1 = sy1;
        this.sx2 = sx2;
        this.sy2 = sy2;

        ImageIcon referencia = new ImageIcon(caminhoImagem);
        imagem = referencia.getImage();
    }

    /**
     * Retângulo de colisão — usado pelo ColisaoHelper
     */
    public Rectangle getRectangulo() {
        return new Rectangle(hitX, hitY, hitLargura, hitAltura);
    }

    // Getters da imagem
    public int getX() {
        return imgX;
    }

    public int getY() {
        return imgY;
    }

    public int getLargura() {
        return imgLargura;
    }

    public int getAltura() {
        return imgAltura;
    }

    public Image getImagem() {
        return imagem;
    }

    public int getSx1() {
        return sx1;
    }

    public int getSy1() {
        return sy1;
    }

    public int getSx2() {
        return sx2;
    }

    public int getSy2() {
        return sy2;
    }

    // Getters do hitbox
    public int getHitX() {
        return hitX;
    }

    public int getHitY() {
        return hitY;
    }

    public int getHitLargura() {
        return hitLargura;
    }

    public int getHitAltura() {
        return hitAltura;
    }
}
