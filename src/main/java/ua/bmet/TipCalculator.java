
package ua.bmet;

public class TipCalculator {

    public static double tip(double sum, int percent) {
        if (!Double.isFinite(sum) || sum < 0 || percent < 0) {
            throw new IllegalArgumentException("Некоректні дані");
        }
        return sum * percent / 100.0;
    }

    public static double splitBill(double sum, int people) {
        if (!Double.isFinite(sum) || sum < 0 || people <= 0) {
            throw new IllegalArgumentException("Некоректні дані");
        }
        return sum / people;
    }
}
