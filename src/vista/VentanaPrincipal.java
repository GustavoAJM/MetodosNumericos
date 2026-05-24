package vista;


import javax.swing.*;
import java.awt.*;
import org.jfree.chart.ChartPanel;


/**
 * Vista: interfaz gráfica de usuario con Swing.
 * Solo se encarga de crear, organizar y mostrar los componentes.
 */
public class VentanaPrincipal extends JFrame {

    private JComboBox<String> metodo;
    private JTextField funcionTxt, aTxt, bTxt, nTxt;
    private JTextArea resultadoArea, formulaArea, iteracionesArea;
    private JPanel panelGrafica;
    private JTabbedPane tabbedPane;
    private JButton btnCalcular, btnLimpiar, btnAyuda;
    private JLabel notaSimpson;

    public VentanaPrincipal() {
        setTitle("Software de Métodos Numéricos - Integración");
        setSize(1200, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Panel superior con datos de entrada
        add(crearPanelEntrada(), BorderLayout.NORTH);

        // Panel central con pestañas
        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Resultados", crearPanelResultados());
        tabbedPane.addTab("Iteraciones Detalladas", crearPanelIteraciones());
        panelGrafica = new JPanel(new BorderLayout());
        tabbedPane.addTab("Gráfica", panelGrafica);
        add(tabbedPane, BorderLayout.CENTER);

        // Panel inferior con información
        add(crearPanelInferior(), BorderLayout.SOUTH);
    }

    private JPanel crearPanelEntrada() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Datos de Entrada"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Función
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Función f(x):"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 3;
        funcionTxt = new JTextField("sin(x)+x^2", 20);
        panel.add(funcionTxt, gbc);

        // Botón ayuda
        gbc.gridx = 4; gbc.gridwidth = 1;
        btnAyuda = new JButton("Ayuda");
        panel.add(btnAyuda, gbc);

        // Límite inferior
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        panel.add(new JLabel("Límite inferior (a):"), gbc);
        gbc.gridx = 1;
        aTxt = new JTextField("0", 10);
        panel.add(aTxt, gbc);

        // Límite superior
        gbc.gridx = 2;
        panel.add(new JLabel("Límite superior (b):"), gbc);
        gbc.gridx = 3;
        bTxt = new JTextField("5", 10);
        panel.add(bTxt, gbc);

        // Particiones
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Número de particiones (n):"), gbc);
        gbc.gridx = 1;
        nTxt = new JTextField("4", 10);
        panel.add(nTxt, gbc);

        gbc.gridx = 2; gbc.gridwidth = 2;
        notaSimpson = new JLabel("(n debe ser par para Simpson Compuesto)");
        notaSimpson.setFont(new Font("Arial", Font.ITALIC, 10));
        notaSimpson.setForeground(Color.GRAY);
        panel.add(notaSimpson, gbc);

        // Método
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 1;
        panel.add(new JLabel("Método de integración:"), gbc);
        gbc.gridx = 1; gbc.gridwidth = 2;
        metodo = new JComboBox<>(new String[]{
                "1. Trapecio",
                "2. Boole",
                "3. Simpson 3/8",
                "4. Simpson 1/3",
                "5. Simpson Compuesto (Abierto)"
        });
        panel.add(metodo, gbc);

        // Botón calcular
        gbc.gridx = 3; gbc.gridwidth = 1;
        btnCalcular = new JButton("Calcular Integral");
        btnCalcular.setBackground(new Color(0, 150, 255));
        btnCalcular.setForeground(Color.WHITE);
        btnCalcular.setFont(new Font("Arial", Font.BOLD, 12));
        panel.add(btnCalcular, gbc);

        // Botón limpiar
        gbc.gridx = 4;
        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBackground(Color.GRAY);
        btnLimpiar.setForeground(Color.WHITE);
        panel.add(btnLimpiar, gbc);

        return panel;
    }

    private JPanel crearPanelResultados() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Resultados"));

        JPanel formulaPanel = new JPanel(new BorderLayout());
        formulaPanel.setBorder(BorderFactory.createTitledBorder("Fórmula del Método"));
        formulaArea = new JTextArea();
        formulaArea.setEditable(false);
        formulaArea.setFont(new Font("Monospaced", Font.BOLD, 12));
        formulaArea.setBackground(new Color(240, 248, 255));
        formulaPanel.add(new JScrollPane(formulaArea), BorderLayout.CENTER);

        JPanel resultadoPanel = new JPanel(new BorderLayout());
        resultadoPanel.setBorder(BorderFactory.createTitledBorder("Resultado de la Integral"));
        resultadoArea = new JTextArea();
        resultadoArea.setEditable(false);
        resultadoArea.setFont(new Font("Monospaced", Font.BOLD, 14));
        resultadoArea.setBackground(new Color(255, 255, 200));
        resultadoPanel.add(new JScrollPane(resultadoArea), BorderLayout.CENTER);

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, formulaPanel, resultadoPanel);
        splitPane.setResizeWeight(0.4);
        panel.add(splitPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelIteraciones() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Iteraciones Detalladas"));
        iteracionesArea = new JTextArea();
        iteracionesArea.setEditable(false);
        iteracionesArea.setFont(new Font("Monospaced", Font.PLAIN, 11));
        panel.add(new JScrollPane(iteracionesArea), BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelInferior() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel.setBorder(BorderFactory.createTitledBorder("Información"));
        JLabel info = new JLabel("✅ Métodos implementados: Trapecio | Boole | Simpson 3/8 | Simpson 1/3 | Simpson Compuesto");
        info.setFont(new Font("Arial", Font.PLAIN, 11));
        panel.add(info);
        return panel;
    }

    // ========== GETTERS para el controlador ==========
    public JComboBox<String> getMetodo() { return metodo; }
    public JTextField getFuncionTxt() { return funcionTxt; }
    public JTextField getATxt() { return aTxt; }
    public JTextField getBTxt() { return bTxt; }
    public JTextField getNTxt() { return nTxt; }
    public JButton getBtnCalcular() { return btnCalcular; }
    public JButton getBtnLimpiar() { return btnLimpiar; }
    public JButton getBtnAyuda() { return btnAyuda; }
    public JTabbedPane getTabbedPane() { return tabbedPane; }
    public JLabel getNotaSimpson() { return notaSimpson; }

    // ========== MÉTODOS PARA ACTUALIZAR LA VISTA ==========
    public void setResultado(String texto) {
        resultadoArea.setText(texto);
    }

    public void setFormula(String texto) {
        formulaArea.setText(texto);
    }

    public void setIteraciones(String texto) {
        iteracionesArea.setText(texto);
    }

    public void limpiarTodo() {
        resultadoArea.setText("");
        formulaArea.setText("");
        iteracionesArea.setText("");
        panelGrafica.removeAll();
        panelGrafica.revalidate();
        panelGrafica.repaint();
    }

    public void mostrarGrafica(ChartPanel chartPanel) {
        panelGrafica.removeAll();
        panelGrafica.add(chartPanel, BorderLayout.CENTER);
        panelGrafica.revalidate();
        panelGrafica.repaint();
    }
}
