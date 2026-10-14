package com.acme.finance.fpna.driver.forecast;

public record MinimumDriverBatchAdjuster(double minimum) implements DriverBatchStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DriverBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
