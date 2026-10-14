package com.acme.finance.fpna.driver.driveroverride;

public record CapDriverWindowAdjuster(double cap) implements DriverWindowStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DriverWindow item, double value) {
        return Math.min(value, cap);
    }
}
