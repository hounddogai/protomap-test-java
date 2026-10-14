package com.acme.finance.fpna.driver.quota;

public record MinimumDriverAdjustmentAdjuster(double minimum) implements DriverAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DriverAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
