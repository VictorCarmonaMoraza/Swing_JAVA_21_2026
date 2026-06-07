import com.formdev.flatlaf.FlatDarculaLaf;

import javax.swing.*;

public class Forma extends JFrame {
    private JPanel panel1;

    public Forma(){
        inicializarForm();
    }

    private void inicializarForm(){
        setContentPane(panel1);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600,400);
        setLocationRelativeTo(null); //Centramos la ventana
    }

    public static void main(String[] args) {
        FlatDarculaLaf.setup(); //Cambiar look and field a modo oscuro
        Forma forma = new Forma();
        forma.setVisible(true);
    }
}
