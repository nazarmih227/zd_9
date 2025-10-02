package k2;

public abstract class Parallelogram implements Figure {
    private final double a;
    private final double b;

    public Parallelogram(double a, double b) {
        this.a = a;
        this.b = b;
    }

    public Parallelogram(double a) {
        this.a = a;
        this.b = a;
    }

    @Override
    public double getArea() {
        return a * b;
    }
}