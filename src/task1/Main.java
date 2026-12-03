package task1;

public class Main {
    public static void main(String[] args) {
        for (Shape s : Shape.values()) {
            System.out.println(
                    "Constant: " + s + " | value (sides): " + s.getSides() + " | ordinal: " + s.ordinal()
            );
        }
    }
}
