package task2;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        TrafficLightSimulator sim = new TrafficLightSimulator();

        while (true) {
            System.out.println(sim);
            sim.changeColor(sim.getCurrentColor());
            Thread.sleep(3000);
        }
    }
}