import controlador.ControladorIntegracion;
import modelo.CalculoIntegral;
import vista.VentanaPrincipal;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            VentanaPrincipal vista = new VentanaPrincipal();
            CalculoIntegral modelo = new CalculoIntegral();
            new ControladorIntegracion(vista, modelo);
            vista.setVisible(true);
        });
    }
}