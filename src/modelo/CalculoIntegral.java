package modelo;

import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

/**
 * Modelo: contiene toda la lógica matemática de integración numérica.
 * Sin dependencias de la interfaz gráfica.
 */
public class CalculoIntegral {

    /**
     * Evalúa una función matemática en un punto x.
     * @param expresion Expresión en formato de cadena (ej: "sin(x)+x^2").
     * @param x Valor de la variable.
     * @return Resultado de f(x), 0 si hay error.
     */
    public double evaluarFuncion(String expresion, double x) {
        try {
            Expression exp = new ExpressionBuilder(expresion)
                    .variable("x")
                    .build()
                    .setVariable("x", x);
            return exp.evaluate();
        } catch (Exception e) {
            return 0;
        }
    }

    // ================= MÉTODO TRAPECIO =================
    public double trapecio(String funcion, double a, double b, int n) {
        double h = (b - a) / n;
        double suma = evaluarFuncion(funcion, a) + evaluarFuncion(funcion, b);
        for (int i = 1; i < n; i++) {
            suma += 2 * evaluarFuncion(funcion, a + i * h);
        }
        return (h / 2) * suma;
    }

    public String generarIteracionesTrapecio(String funcion, double a, double b, int n) {
        StringBuilder sb = new StringBuilder();
        double h = (b - a) / n;

        sb.append("ITERACIONES - MÉTODO DEL TRAPECIO\n");
        sb.append("=".repeat(60)).append("\n");
        sb.append(String.format("Δ = (b - a)/n = (%.4f - %.4f)/%d = %.6f\n\n", b, a, n, h));

        sb.append("Cálculo de los valores de f(x):\n");
        sb.append(String.format("f(x₀) = f(%.4f) = %.6f\n", a, evaluarFuncion(funcion, a)));
        sb.append(String.format("f(xₙ) = f(%.4f) = %.6f\n", b, evaluarFuncion(funcion, b)));

        double suma = evaluarFuncion(funcion, a) + evaluarFuncion(funcion, b);
        for (int i = 1; i < n; i++) {
            double xi = a + i * h;
            double fxi = evaluarFuncion(funcion, xi);
            sb.append(String.format("f(x_%d) = f(%.4f) = %.6f → +2*%.6f = +%.6f\n", i, xi, fxi, fxi, 2*fxi));
            suma += 2 * fxi;
        }

        sb.append("\nSuma total = ").append(String.format("%.6f\n", suma));
        sb.append(String.format("I = (%.6f/2) * %.6f = %.6f", h, suma, (h/2)*suma));

        return sb.toString();
    }

    // ================= MÉTODO BOOLE =================
    public double boole(String funcion, double a, double b) {
        double h = (b - a) / 4;
        double[] x = new double[5];
        double[] y = new double[5];
        for (int i = 0; i <= 4; i++) {
            x[i] = a + i * h;
            y[i] = evaluarFuncion(funcion, x[i]);
        }
        return (2 * h / 45) * (7*y[0] + 32*y[1] + 12*y[2] + 32*y[3] + 7*y[4]);
    }

    public String generarIteracionesBoole(String funcion, double a, double b) {
        StringBuilder sb = new StringBuilder();
        double h = (b - a) / 4;

        sb.append("ITERACIONES - MÉTODO DE JORGE BOOLE\n");
        sb.append("=".repeat(60)).append("\n");
        sb.append(String.format("Δ = (b - a)/4 = (%.4f - %.4f)/4 = %.6f\n\n", b, a, h));

        double[] x = new double[5];
        double[] y = new double[5];

        sb.append("Cálculo de los valores de f(x):\n");
        for (int i = 0; i <= 4; i++) {
            x[i] = a + i * h;
            y[i] = evaluarFuncion(funcion, x[i]);
            sb.append(String.format("f(x_%d) = f(%.4f) = %.6f\n", i, x[i], y[i]));
        }

        int[] coeficientes = {7, 32, 12, 32, 7};
        double sumaCoef = 0;
        sb.append("\nAplicando coeficientes:\n");
        for (int i = 0; i <= 4; i++) {
            double termino = coeficientes[i] * y[i];
            sumaCoef += termino;
            sb.append(String.format("%d * f(x_%d) = %d * %.6f = %.6f\n",
                    coeficientes[i], i, coeficientes[i], y[i], termino));
        }

        sb.append(String.format("\nSuma = 7f(x₀)+32f(x₁)+12f(x₂)+32f(x₃)+7f(x₄) = %.6f\n", sumaCoef));
        sb.append(String.format("I = (2*%.6f/45) * %.6f = %.8f", h, sumaCoef, (2*h/45)*sumaCoef));

        return sb.toString();
    }

    // ================= SIMPSON 3/8 =================
    public double simpson38(String funcion, double a, double b) {
        double h = (b - a) / 3;
        double[] x = new double[4];
        double[] y = new double[4];
        for (int i = 0; i <= 3; i++) {
            x[i] = a + i * h;
            y[i] = evaluarFuncion(funcion, x[i]);
        }
        return (3 * h / 8) * (y[0] + 3*y[1] + 3*y[2] + y[3]);
    }

    public String generarIteracionesSimpson38(String funcion, double a, double b) {
        StringBuilder sb = new StringBuilder();
        double h = (b - a) / 3;

        sb.append("ITERACIONES - MÉTODO SIMPSON 3/8\n");
        sb.append("=".repeat(60)).append("\n");
        sb.append(String.format("Δ = (b - a)/3 = (%.4f - %.4f)/3 = %.6f\n\n", b, a, h));

        double[] x = new double[4];
        double[] y = new double[4];

        sb.append("Cálculo de los valores de f(x):\n");
        for (int i = 0; i <= 3; i++) {
            x[i] = a + i * h;
            y[i] = evaluarFuncion(funcion, x[i]);
            sb.append(String.format("f(x_%d) = f(%.4f) = %.6f\n", i, x[i], y[i]));
        }

        double suma = y[0] + 3*y[1] + 3*y[2] + y[3];
        sb.append(String.format("\nSuma = f(x₀)+3f(x₁)+3f(x₂)+f(x₃) = %.6f\n", suma));
        sb.append(String.format("I = (3*%.6f/8) * %.6f = %.8f", h, suma, (3*h/8)*suma));

        return sb.toString();
    }

    // ================= SIMPSON 1/3 =================
    public double simpson13(String funcion, double a, double b) {
        double h = (b - a) / 2;
        double x0 = a;
        double x1 = a + h;
        double x2 = b;
        return (h / 3) * (evaluarFuncion(funcion, x0) + 4*evaluarFuncion(funcion, x1) + evaluarFuncion(funcion, x2));
    }

    public String generarIteracionesSimpson13(String funcion, double a, double b) {
        StringBuilder sb = new StringBuilder();
        double h = (b - a) / 2;

        sb.append("ITERACIONES - MÉTODO SIMPSON 1/3\n");
        sb.append("=".repeat(60)).append("\n");
        sb.append(String.format("Δ = (b - a)/2 = (%.4f - %.4f)/2 = %.6f\n\n", b, a, h));

        double x0 = a;
        double x1 = a + h;
        double x2 = b;

        double fx0 = evaluarFuncion(funcion, x0);
        double fx1 = evaluarFuncion(funcion, x1);
        double fx2 = evaluarFuncion(funcion, x2);

        sb.append("Cálculo de los valores de f(x):\n");
        sb.append(String.format("f(x₀) = f(%.4f) = %.6f\n", x0, fx0));
        sb.append(String.format("f(x₁) = f(%.4f) = %.6f\n", x1, fx1));
        sb.append(String.format("f(x₂) = f(%.4f) = %.6f\n", x2, fx2));

        double suma = fx0 + 4*fx1 + fx2;
        sb.append(String.format("\nSuma = f(x₀)+4f(x₁)+f(x₂) = %.6f\n", suma));
        sb.append(String.format("I = (%.6f/3) * %.6f = %.8f", h, suma, (h/3)*suma));

        return sb.toString();
    }

    // ================= SIMPSON COMPUESTO =================
    public double simpsonCompuesto(String funcion, double a, double b, int n) {
        if (n % 2 != 0) n++;
        double h = (b - a) / n;
        double suma = evaluarFuncion(funcion, a) + evaluarFuncion(funcion, b);
        for (int i = 1; i < n; i++) {
            if (i % 2 == 0) {
                suma += 2 * evaluarFuncion(funcion, a + i * h);
            } else {
                suma += 4 * evaluarFuncion(funcion, a + i * h);
            }
        }
        return (h / 3) * suma;
    }

    public String generarIteracionesSimpsonCompuesto(String funcion, double a, double b, int n) {
        StringBuilder sb = new StringBuilder();
        double h = (b - a) / n;

        sb.append("ITERACIONES - MÉTODO SIMPSON COMPUESTO (ABIERTO)\n");
        sb.append("=".repeat(60)).append("\n");
        sb.append(String.format("Δ = (b - a)/n = (%.4f - %.4f)/%d = %.6f\n\n", b, a, n, h));

        sb.append("Cálculo de los valores de f(x) con coeficientes:\n");
        sb.append("f(x₀) → coeficiente 1\n");
        sb.append("f(xₙ) → coeficiente 1\n");
        sb.append("Para i = 1 a n-1: impar → 4, par → 2\n\n");

        double suma = evaluarFuncion(funcion, a) + evaluarFuncion(funcion, b);
        sb.append(String.format("f(x₀) = f(%.4f) = %.6f (coef 1) → %.6f\n", a, evaluarFuncion(funcion, a), evaluarFuncion(funcion, a)));
        sb.append(String.format("f(x_%d) = f(%.4f) = %.6f (coef 1) → %.6f\n", n, b, evaluarFuncion(funcion, b), evaluarFuncion(funcion, b)));

        for (int i = 1; i < n; i++) {
            double xi = a + i * h;
            double fxi = evaluarFuncion(funcion, xi);
            int coef = (i % 2 == 0) ? 2 : 4;
            suma += coef * fxi;
            sb.append(String.format("f(x_%d) = f(%.4f) = %.6f (coef %d) → +%.6f\n", i, xi, fxi, coef, coef * fxi));
        }

        sb.append(String.format("\nSuma total = %.6f\n", suma));
        sb.append(String.format("I = (%.6f/3) * %.6f = %.8f", h, suma, (h/3)*suma));

        return sb.toString();
    }
}