import java.util.Locale;
import java.util.Scanner;
import java.util.function.DoubleUnaryOperator;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("=== Calc 3 Calculator (Java) ===");
        System.out.println("1) Arc Length");
        System.out.println("2) Dot Product");
        System.out.println("3) Cross Product (3D)");
        System.out.println("4) Run Demo (same idea as your C++ zip)");
        System.out.println("0) Exit");

        while (true) {
            int choice = readInt(in, "\nChoice: ");

            if (choice == 0) {
                System.out.println("Goodbye!");
                break;
            }

            try {
                if (choice == 1) {
                    runArcLength(in);
                } else if (choice == 2) {
                    runDot(in);
                } else if (choice == 3) {
                    runCross(in);
                } else if (choice == 4) {
                    runDemo();
                } else {
                    System.out.println("Invalid option.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        in.close();
    }

    private static void runDemo() {
        System.out.println("\n--- Demo ---");

        DoubleUnaryOperator f = Math::sin;
        DoubleUnaryOperator df = Math::cos;

        double length = ArcLength.arcLength(f, df, 0.0, Math.PI, 10_000);
        System.out.printf(Locale.ROOT, "Arc Length of y = sin(x) from 0 to pi: %.6f%n", length);

        double[] v1 = {1, 2, 3};
        double[] v2 = {4, 5, 6};

        double dot = VectorMath.dot(v1, v2);
        System.out.println("Dot Product of [1,2,3] and [4,5,6]: " + dot);

        double[] cross = VectorMath.cross3(v1, v2);
        System.out.println("Cross Product of [1,2,3] and [4,5,6]: " + VectorMath.format(cross));
    }

    private static void runArcLength(Scanner in) {
        System.out.println("\nArc Length: choose a function");
        System.out.println("1) sin(x)");
        System.out.println("2) cos(x)");
        System.out.println("3) x^2");
        System.out.println("4) e^x");

        int fChoice = readInt(in, "Function (1-4): ");

        DoubleUnaryOperator f;
        DoubleUnaryOperator df;

        if (fChoice == 1) {
            f = Math::sin;
            df = Math::cos;
        } else if (fChoice == 2) {
            f = Math::cos;
            df = x -> -Math.sin(x);
        } else if (fChoice == 3) {
            f = x -> x * x;
            df = x -> 2 * x;
        } else if (fChoice == 4) {
            f = Math::exp;
            df = Math::exp;
        } else {
            System.out.println("Invalid function.");
            return;
        }

        double a = readDouble(in, "a (start x): ");
        double b = readDouble(in, "b (end x): ");
        int steps = readInt(in, "steps (example 10000): ");
        if (steps <= 0) throw new IllegalArgumentException("steps must be > 0");

        double len = ArcLength.arcLength(f, df, a, b, steps);
        System.out.printf(Locale.ROOT, "Arc length ≈ %.6f%n", len);
    }

    private static void runDot(Scanner in) {
        System.out.println("\nDot Product");
        System.out.println("Type vectors like: 1 2 3   OR   1,2,3");

        double[] a = readVector(in, "Vector A: ");
        double[] b = readVector(in, "Vector B: ");

        double result = VectorMath.dot(a, b);
        System.out.printf(Locale.ROOT, "Dot(A,B) = %.6f%n", result);
    }

    private static void runCross(Scanner in) {
        System.out.println("\nCross Product (3D only)");
        System.out.println("Type vectors like: 1 2 3   OR   1,2,3");

        double[] a = readVector(in, "Vector A (3 numbers): ");
        double[] b = readVector(in, "Vector B (3 numbers): ");

        double[] result = VectorMath.cross3(a, b);
        System.out.println("Cross(A,B) = " + VectorMath.format(result));
    }

    private static double[] readVector(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim();
            if (line.isEmpty()) {
                System.out.println("Please type something.");
                continue;
            }

            String normalized = line.replace(",", " ");
            String[] parts = normalized.trim().split("\\s+");

            double[] v = new double[parts.length];
            try {
                for (int i = 0; i < parts.length; i++) {
                    v[i] = Double.parseDouble(parts[i]);
                }
                return v;
            } catch (NumberFormatException e) {
                System.out.println("Invalid vector. Example: 1 2 3");
            }
        }
    }

    private static int readInt(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = in.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("That is not a whole number. Try again.");
            }
        }
    }

    private static double readDouble(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = in.nextLine().trim();
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("That is not a number. Try again.");
            }
        }
    }
}