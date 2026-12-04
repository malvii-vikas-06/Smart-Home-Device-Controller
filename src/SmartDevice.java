
public interface SmartDevice {

    // Abstract methods
    void turnOn();

    void turnOff();

    String getStatus();

    // Default method
    default void reset() {
        System.out.println("Resetting device to factory defaults...");
        turnOff();
    }
}
