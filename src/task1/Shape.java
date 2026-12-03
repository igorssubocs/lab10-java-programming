package task1;

public enum Shape {
    SQUARE(4),
    RECTANGLE(4),
    CIRCLE(0),
    TRAPEZOID(4),
    RHOMBUS(4),
    TRIANGLE(3),
    OVAL(0),
    HEXAGON(6);

    private final int sides;

    Shape(int sides) {
        this.sides = sides;
    }

    public int getSides() {
        return sides;
    }
}
