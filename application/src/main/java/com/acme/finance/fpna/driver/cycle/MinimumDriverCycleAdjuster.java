package com.acme.finance.fpna.driver.cycle;

public record MinimumDriverCycleAdjuster(double minimum) implements DriverCycleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DriverCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
