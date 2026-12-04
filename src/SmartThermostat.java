
public class SmartThermostat implements SmartDevice {

    private boolean isOn;
    private double temperature;

    // Constructor
    public SmartThermostat() {
        isOn = false;
        temperature = 22.0;
    }

    // Set temperature
    public void setTemperature(double temp) {
        temperature = temp;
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
            return "Thermostat is ON, set to "
                    + temperature + "°C";
        } else {
            return "Thermostat is OFF";
        }
    }
}
