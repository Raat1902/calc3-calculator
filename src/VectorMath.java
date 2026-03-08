import java.util.Arrays;

public final class VectorMath {
    private VectorMath() {}

    public static double dot(double[] a, double[] b) {
        if (a == null || b == null) throw new IllegalArgumentException("Vector cannot be null");
        if (a.length != b.length) throw new IllegalArgumentException("Vectors must have same length");
        double sum = 0.0;
        for (int i = 0; i < a.length; i++) sum += a[i] * b[i];
        return sum;
    }

    public static double[] cross3(double[] a, double[] b) {
        if (a == null || b == null) throw new IllegalArgumentException("Vector cannot be null");
        if (a.length != 3 || b.length != 3) throw new IllegalArgumentException("Cross product requires 3D vectors");
        return new double[] {
                a[1] * b[2] - a[2] * b[1],
                a[2] * b[0] - a[0] * b[2],
                a[0] * b[1] - a[1] * b[0]
        };
    }

    public static String format(double[] v) {
        return Arrays.toString(v);
    }
}
