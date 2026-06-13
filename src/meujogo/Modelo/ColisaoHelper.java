package meujogo.Modelo;

import java.awt.Rectangle;

public class ColisaoHelper {

    public static Rectangle getRectanguloPlayer(Player player) {
        return new Rectangle(
                player.getHitX(),
                player.getHitY(),
                player.getHitLargura(),
                player.getHitAltura()
        );
    }

    /**
     * Usa o hitbox definido na plataforma, não a imagem
     */
    public static Rectangle getRectanguloPlataforma(Plataforma plataforma) {
        return new Rectangle(
                plataforma.getHitX(),
                plataforma.getHitY(),
                plataforma.getHitLargura(),
                plataforma.getHitAltura()
        );
    }

    public static boolean verificarPouso(Player player, Plataforma plataforma) {
        Rectangle retPlayer = getRectanguloPlayer(player);
        Rectangle retPlataforma = getRectanguloPlataforma(plataforma);

        int basePlayer = player.getHitY() + player.getHitAltura();

        boolean colidiuHorizontalmente
                = retPlayer.x + retPlayer.width > retPlataforma.x
                && retPlayer.x < retPlataforma.x + retPlataforma.width;

        boolean caindoSobrePlataforma
                = player.getDy() > 0
                && basePlayer >= retPlataforma.y
                && basePlayer <= retPlataforma.y + 10;

        if (colidiuHorizontalmente && caindoSobrePlataforma) {
            player.pousar(retPlataforma.y - player.getHitAltura() - player.getHitOffsetY());
            return true;
        }

        return false;
    }
}
