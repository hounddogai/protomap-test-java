package com.acme.finance.fpna.driver.driveroverride;

public record MinimumDriverScheduleAdjuster(double minimum) implements DriverScheduleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DriverSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
