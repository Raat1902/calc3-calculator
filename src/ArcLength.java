import java.util.function.DoubleUnaryOperator;

/**
 * Numerical arc length calculator for y = f(x) using:
 * L = ∫ sqrt(1 + (f'(x))^2) dx
 *
 * Uses a simple Riemann sum (midpoint).
 */
public final class ArcLength {
    private ArcLength() {}

    public static double arcLength(
            DoubleUnaryOperator f,
            DoubleUnaryOperator df,
            double a,
            double b,
            int steps
    ) {
        if (steps <= 0) throw new IllegalArgumentException("steps must be > 0");
        if (a == b) return 0.0;

        double dx = (b - a) / steps;
        double total = 0.0;

        for (int i = 0; i < steps; i++) {
            double xMid = a + (i + 0.5) * dx;
            double slope = df.applyAsDouble(xMid);
            total += Math.sqrt(1.0 + slope * slope) * dx;
        }

        return Math.abs(total);
    }
}