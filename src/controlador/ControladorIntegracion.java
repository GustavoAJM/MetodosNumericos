package controlador;

import modelo.CalculoIntegral;
import vista.VentanaPrincipal;
import javax.swing.*;
import java.awt.*;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

/**
 * Controlador: recibe eventos de la vista, utiliza el modelo y actualiza la vista.
 */
public class ControladorIntegracion {

    private VentanaPrincipal vista;
    private CalculoIntegral modelo;

    public ControladorIntegracion(VentanaPrincipal vista, CalculoIntegral modelo) {
        this.vista = vista;
        this.modelo = modelo;
        configurarEventos();
    }

    private void configurarEventos() {
        vista.getBtnCalcular().addActionListener(e -> resolver());
        vista.getBtnLimpiar().addActionListener(e -> vista.limpiarTodo());
        vista.getBtnAyuda().addActionListener(e -> mostrarAyuda());
    }

    private void resolver() {
        try {
            String funcion = vista.getFuncionTxt().getText();
            double a = Double.parseDouble(vista.getATxt().getText());
            double b = Double.parseDouble(vista.getBTxt().getText());
            int n = Integer.parseInt(vista.getNTxt().getText());
            int metodoIdx = vista.getMetodo().getSelectedIndex();

            // Limpiar áreas
            vista.limpiarTodo();

            // Encabezado
            StringBuilder resultadoTexto = new StringBuilder();
            resultadoTexto.append("=".repeat(60)).append("\n");
            resultadoTexto.append("INTEGRACIÓN NUMÉRICA\n");
            resultadoTexto.append("=".repeat(60)).append("\n");
            resultadoTexto.append(String.format("Función: f(x) = %s\n", funcion));
            resultadoTexto.append(String.format("Intervalo: [%.4f, %.4f]\n", a, b));
            if (metodoIdx == 0 || metodoIdx == 4) {
                resultadoTexto.append(String.format("Particiones: n = %d\n", n));
            }
            resultadoTexto.append("=".repeat(60)).append("\n\n");

            double resultadoIntegral = 0;
            String formula = "";
            String iteraciones = "";

            switch (metodoIdx) {
                case 0: // Trapecio
                    formula = "MÉTODO DEL TRAPECIO\n\n" +
                            "Fórmula: I = (Δ/2)[f(x₀) + 2f(x₁) + 2f(x₂) + ... + f(xₙ)]\n" +
                            "Donde: Δ = (b - a)/n\n\n" +
                            "Procedimiento:\n" +
                            "1. Dividir el intervalo [a,b] en n subintervalos\n" +
                            "2. Calcular el ancho de cada trapecio: h = (b-a)/n\n" +
                            "3. Sumar las áreas de todos los trapecios";
                    resultadoIntegral = modelo.trapecio(funcion, a, b, n);
                    iteraciones = modelo.generarIteracionesTrapecio(funcion, a, b, n);
                    resultadoTexto.append(String.format("RESULTADO: %.8f\n", resultadoIntegral));
                    break;

                case 1: // Boole
                    formula = "MÉTODO DE JORGE BOOLE\n\n" +
                            "Fórmula: I = (2Δ/45)[7f(x₀) + 32f(x₁) + 12f(x₂) + 32f(x₃) + 7f(x₄)]\n" +
                            "Donde: Δ = (b - a)/4\n\n" +
                            "Procedimiento:\n" +
                            "1. Dividir el intervalo en 4 subintervalos iguales\n" +
                            "2. Evaluar la función en los 5 puntos\n" +
                            "3. Aplicar los coeficientes: 7, 32, 12, 32, 7";
                    resultadoIntegral = modelo.boole(funcion, a, b);
                    iteraciones = modelo.generarIteracionesBoole(funcion, a, b);
                    resultadoTexto.append(String.format("RESULTADO: %.8f\n", resultadoIntegral));
                    break;

                case 2: // Simpson 3/8
                    formula = "MÉTODO DE SIMPSON 3/8\n\n" +
                            "Fórmula: I = (3Δ/8)[f(x₀) + 3f(x₁) + 3f(x₂) + f(x₃)]\n" +
                            "Donde: Δ = (b - a)/3\n\n" +
                            "Procedimiento:\n" +
                            "1. Dividir el intervalo en 3 subintervalos iguales\n" +
                            "2. Evaluar la función en los 4 puntos\n" +
                            "3. Aplicar los coeficientes: 1, 3, 3, 1";
                    resultadoIntegral = modelo.simpson38(funcion, a, b);
                    iteraciones = modelo.generarIteracionesSimpson38(funcion, a, b);
                    resultadoTexto.append(String.format("RESULTADO: %.8f\n", resultadoIntegral));
                    break;

                case 3: // Simpson 1/3
                    formula = "MÉTODO DE SIMPSON 1/3\n\n" +
                            "Fórmula: I = (Δ/3)[f(x₀) + 4f(x₁) + f(x₂)]\n" +
                            "Donde: Δ = (b - a)/2\n\n" +
                            "Procedimiento:\n" +
                            "1. Dividir el intervalo en 2 subintervalos iguales\n" +
                            "2. Evaluar la función en los 3 puntos\n" +
                            "3. Aplicar los coeficientes: 1, 4, 1";
                    resultadoIntegral = modelo.simpson13(funcion, a, b);
                    iteraciones = modelo.generarIteracionesSimpson13(funcion, a, b);
                    resultadoTexto.append(String.format("RESULTADO: %.8f\n", resultadoIntegral));
                    break;

                case 4: // Simpson Compuesto
                    if (n % 2 != 0) {
                        JOptionPane.showMessageDialog(vista,
                                "Para Simpson Compuesto, n debe ser un número par.\nSe ajustará a n = " + (n + 1),
                                "Advertencia", JOptionPane.WARNING_MESSAGE);
                        n++;
                        vista.getNTxt().setText(String.valueOf(n));
                    }
                    formula = "MÉTODO DE SIMPSON COMPUESTO (ABIERTO)\n\n" +
                            "Fórmula: I = (Δ/3)[f(x₀) + 4f(x₁) + 2f(x₂) + 4f(x₃) + ... + f(xₙ)]\n" +
                            "Donde: Δ = (b - a)/n (n debe ser par)\n\n" +
                            "Procedimiento:\n" +
                            "1. Dividir el intervalo en n subintervalos (n par)\n" +
                            "2. Evaluar la función en todos los puntos\n" +
                            "3. Aplicar coeficientes: 1,4,2,4,2,...,4,1";
                    resultadoIntegral = modelo.simpsonCompuesto(funcion, a, b, n);
                    iteraciones = modelo.generarIteracionesSimpsonCompuesto(funcion, a, b, n);
                    resultadoTexto.append(String.format("RESULTADO: %.8f\n", resultadoIntegral));
                    break;
            }

            // Actualizar vista
            vista.setFormula(formula);
            vista.setResultado(resultadoTexto.toString());
            vista.setIteraciones(iteraciones);
            vista.mostrarGrafica(crearPanelGrafica(funcion, a, b));
            vista.getTabbedPane().setSelectedIndex(0);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista,
                    "Error en los datos ingresados:\n" + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            ex.printStackTrace();
        }
    }

    private ChartPanel crearPanelGrafica(String funcion, double a, double b) {
        XYSeries serie = new XYSeries("f(x)");
        double extension = (b - a) * 0.1;
        double inicio = a - extension;
        double fin = b + extension;

        for (double x = inicio; x <= fin; x += (fin - inicio) / 500) {
            try {
                double y = modelo.evaluarFuncion(funcion, x);
                if (!Double.isNaN(y) && !Double.isInfinite(y)) {
                    serie.add(x, y);
                }
            } catch (Exception e) {
                // ignorar puntos con error
            }
        }

        XYSeriesCollection dataset = new XYSeriesCollection();
        dataset.addSeries(serie);

        JFreeChart chart = ChartFactory.createXYLineChart(
                "Gráfica de la Función f(x)",
                "x",
                "f(x)",
                dataset
        );

        return new ChartPanel(chart);
    }

    private void mostrarAyuda() {
        String ayuda = """
            FUNCIONES MATEMÁTICAS SOPORTADAS:
            
            • sin(x) - Seno
            • cos(x) - Coseno
            • tan(x) - Tangente
            • exp(x) - Exponencial
            • log(x) - Logaritmo natural
            • sqrt(x) - Raíz cuadrada
            • x^2 - Potencia (usar ^)
            • pi - Constante PI
            • e - Constante de Euler
            
            EJEMPLOS:
            • sin(x)+cos(x)
            • x^2 + 2*x + 1
            • exp(-x^2)
            • sqrt(x) + log(x)
            • sin(x^2)
            """;
        JTextArea textArea = new JTextArea(ayuda);
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JOptionPane.showMessageDialog(vista, new JScrollPane(textArea),
                "Ayuda - Funciones Matemáticas", JOptionPane.INFORMATION_MESSAGE);
    }
}