
public class Main {

    public static void main(String[] args) {

        // Create SmartLight object
        SmartLight light = new SmartLight();

        System.out.println("===== SMART LIGHT =====");

        System.out.println(light.getStatus());

        light.turnOn();
        light.setBrightness(80);

        System.out.println(light.getStatus());

        light.turnOff();

        System.out.println(light.getStatus());


        // Create SmartThermostat object
        SmartThermostat thermostat =
                new SmartThermostat();

        System.out.println("\n===== SMART THERMOSTAT =====");

        System.out.println(thermostat.getStatus());

        thermostat.turnOn();
        thermostat.setTemperature(24.5);

        System.out.println(thermostat.getStatus());


        // Reset thermostat
        System.out.println("\n===== RESET DEVICE =====");

        thermostat.reset();

        System.out.println(thermostat.getStatus());
    }
}
