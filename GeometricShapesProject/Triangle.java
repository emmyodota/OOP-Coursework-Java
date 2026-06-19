public class Triangle extends Shape {
    private double s1, s2, s3;

    public Triangle(String color, boolean filled, double s1, double s2, double s3) throws InvalidShapeException {
        super(color, filled);
        if (s1 <= 0 || s2 <= 0 || s3 <= 0) {
            throw new InvalidShapeException("Triangle sides must be positive.");
        }
        // Enforce Triangle Inequality Rule: sum of 2 sides must be greater than the 3rd side
        if ((s1 + s2 <= s3) || (s1 + s3 <= s2) || (s2 + s3 <= s1)) {
            throw new InvalidShapeException("Triangle Inequality Violation: The given sides do not form a valid triangle.");
        }
        this.s1 = s1;
        this.s2 = s2;
        this.s3 = s3;
    }

    @Override
    public double getArea() {
        // Heron's Formula for area of triangle via side calculations
        double s = getPerimeter() / 2;
        return Math.sqrt(s * (s - s1) * (s - s2) * (s - s3));
    }

    @Override
    public double getPerimeter() {
        return s1 + s2 + s3;
    }

    @Override
    public void resize(double factor) throws InvalidShapeException {
        if (factor <= 0) throw new InvalidShapeException("Resize factor must be positive!");
        this.s1 *= factor;
        this.s2 *= factor;
        this.s3 *= factor;
    }

    @Override
    public String toString() {
        return "Triangle [" + super.toString() + ", Sides=" + s1 + ", " + s2 + ", " + s3 + "]";
    }
}
