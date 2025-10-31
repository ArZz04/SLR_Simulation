package model;

public class DiscreteMaths {

    public double sumX(DataSet dataset) {
        double sum = 0;
        for (DataPoint p : dataset.getData()) {
            sum += p.getX();
        }
        return sum;
    }

    public double sumY(DataSet dataset) {
        double sum = 0;
        for (DataPoint p : dataset.getData()) {
            sum += p.getY();
        }
        return sum;
    }

    public double sumXY(DataSet dataset) {
        double sum = 0;
        for (DataPoint p : dataset.getData()) {
            sum += p.getX() * p.getY();
        }
        return sum;
    }

    public double sumXSquare(DataSet dataset) {
        double sum = 0;
        for (DataPoint p : dataset.getData()) {
            sum += Math.pow(p.getX(), 2);
        }
        return sum;
    }
}
