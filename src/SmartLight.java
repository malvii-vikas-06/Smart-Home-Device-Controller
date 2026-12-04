
public class SmartLight implements SmartDevice {

    private boolean isOn;
    private int brightness;

    // Constructor
    public SmartLight() {
        isOn = false;
        brightness = 50;
    }

    // Set brightness
    public void setBrightness(int level) {
        if (level >= 0 && level <= 100) {
            brightness = level;
        } else {
            System.out.println("Invalid brightness level!");
        }
    }

    // Turn ON
    @Override
    public void turnOn() {
        isOn = true;
    }

    // Turn OFF
    @Override
    public void turnOff() {
        isOn = false;
    }

    // Get status
    @Override
    public String getStatus() {
        if (isOn) {
            return "Light is ON at " + brightness + "% brightness";
        } else {
            return "Light is OFF";
        }
    }
}
