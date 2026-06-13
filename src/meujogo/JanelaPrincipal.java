
package meujogo;

import javax.swing.JFrame;
import meujogo.Modelo.Fase;

public class JanelaPrincipal extends JFrame {
    public JanelaPrincipal (){
        add(new Fase());
        setTitle("Meu Jogo");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        this.setResizable(false);
        setVisible(true);
        
    }
    public static void main(String[] args) {
        new JanelaPrincipal();
    }
}
