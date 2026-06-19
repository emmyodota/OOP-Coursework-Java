public class ShapeDemo {

    public static void printAreas(Shape[] shapes) {
        System.out.println("--- Printing All Shapes Areas (Dynamic Binding) ---");
        for (Shape s : shapes) {
            if (s != null) {
                // Dynamic binding occurs here: calls appropriate subclass getArea()
                System.out.printf("Type: %-30s | Area: %.2f\n", s.getClass().getSimpleName(), s.getArea());
            }
        }
    }

    public static Shape largest(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) return null;
        Shape maxShape = shapes[0];
        for (Shape s : shapes) {
            if (s != null && s.getArea() > maxShape.getArea()) {
                maxShape = s;
            }
        }
        return maxShape;
    }

    public static void main(String[] args) {
        Shape[] sampleCollection = new Shape[4];

        try {
            // Populate Valid Shapes
            sampleCollection[0] = new Circle("Red", true, 5.0); // Area ~78.54
            sampleCollection[1] = new Rectangle("Blue", false, 4.0, 6.0); // Area 24.0
            sampleCollection[2] = new Triangle("Green", true, 3.0, 4.0, 5.0); // Area 6.0

            printAreas(sampleCollection);

            Shape biggest = largest(sampleCollection);
            System.out.println("\n👑 The largest shape is: " + biggest);

        } catch (InvalidShapeException e) {
            System.out.println("Unexpected failure initialization: " + e.getMessage());
        }

        System.out.println("\n--- Demonstrating Exception Interception Box ---");
        // Demonstrate handling an invalid construction crash gracefully via explicit try-catch
        try {
            System.out.println("Attempting to build impossible triangle with lengths (1, 2, 10)...");
            new Triangle("Yellow", false, 1.0, 2.0, 10.0);
        } catch (InvalidShapeException e) {
            System.out.println("Successfully caught violation: " + e.getMessage());
        }
    }
}
