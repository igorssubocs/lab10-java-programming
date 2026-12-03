package task2;

public class TrafficLightSimulator {
    private TrafficLight currentColor = TrafficLight.RED;

    public void changeColor(TrafficLight color) {
        switch (color) {
            case RED:
                currentColor = TrafficLight.GREEN;
                break;
            case GREEN:
                currentColor = TrafficLight.YELLOW;
                break;
            case YELLOW:
                currentColor = TrafficLight.RED;
                break;
        }
    }

    public TrafficLight getCurrentColor() {
        return currentColor;
    }

    @Override
    public String toString() {
        return "Current light: " + currentColor;
    }
}
