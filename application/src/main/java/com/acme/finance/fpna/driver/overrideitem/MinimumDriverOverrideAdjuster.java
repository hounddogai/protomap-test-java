package com.acme.finance.fpna.driver.overrideitem;

public record MinimumDriverOverrideAdjuster(double minimum) implements DriverOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DriverOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
