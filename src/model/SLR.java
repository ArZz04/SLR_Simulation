package model;

public class SLR {

    private double intercept;   // B0
    private double slope;       // B1

    public void fit(DataSet dataset) {
        int n = dataset.size();
        DiscreteMaths dm = new DiscreteMaths();

        double sumX = dm.sumX(dataset);
        double sumY = dm.sumY(dataset);
        double sumXY = dm.sumXY(dataset);
        double sumXSquare = dm.sumXSquare(dataset);

        // Fórmulas de regresión lineal
        slope = (n * sumXY - sumX * sumY) / (n * sumXSquare - Math.pow(sumX, 2));  // B1
        intercept = (sumY - slope * sumX) / n;  // B0
    }

    public double predict(double x) {
        return intercept + slope * x;
    }

    public double getSlope() {
        return slope;
    }

    public double getIntercept() {
        return intercept;
    }

    public static void calculateSimpleLinearRegression() {
        DataSet ds = new DataSet();

        // Crear el modelo y ajustarlo
        SLR linearRegression = new SLR();
        linearRegression.fit(ds);

        // Obtener coeficientes
        double interceptLinear = linearRegression.getIntercept();
        double slopeLinear = linearRegression.getSlope();

        // Imprimir la ecuación general
        System.out.println("-----------------------------| SIMPLE LINEAR REGRESSION |-----------------------------");
        System.out.println("Modelo:     Y = a + bX + e");
        System.out.printf("Ecuación ajustada:  Ŷ = %.2f + %.2fX%n", interceptLinear, slopeLinear);

        // Interpretación
        System.out.println("\nInterpretación:");
        System.out.printf("  a (intercepto) = %.2f → Ventas estimadas sin inversión publicitaria.%n", interceptLinear);
        System.out.printf("  b (pendiente)  = %.2f → Incremento en ventas por cada millón invertido en publicidad.%n", slopeLinear);
        System.out.println("  e (error)      = Y_real - Ŷ → Diferencia entre el valor real y el valor estimado por el modelo.");

        // Simulación de al menos 5 valores de X
        System.out.println("\nSimulación de ventas estimadas:");
        double[] valoresX = {20, 30, 40, 50, 60};
        for (double x : valoresX) {
            double yPred = linearRegression.predict(x);
            System.out.printf("  Para X = %.2f → Ŷ = %.2f%n", x, yPred);
        }

        System.out.println("----------------------------------------------------------------------------------------\n");
    }
}
