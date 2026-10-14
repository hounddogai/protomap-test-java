package com.acme.finance.fpna.driver.driveroverride;

public record CapDriverScheduleAdjuster(double cap) implements DriverScheduleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DriverSchedule item, double value) {
        return Math.min(value, cap);
    }
}
