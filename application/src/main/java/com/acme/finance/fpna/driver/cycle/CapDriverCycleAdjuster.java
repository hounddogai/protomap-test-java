package com.acme.finance.fpna.driver.cycle;

public record CapDriverCycleAdjuster(double cap) implements DriverCycleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DriverCycle item, double value) {
        return Math.min(value, cap);
    }
}
