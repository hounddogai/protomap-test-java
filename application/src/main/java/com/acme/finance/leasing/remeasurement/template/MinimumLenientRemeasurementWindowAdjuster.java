package com.acme.finance.leasing.remeasurement.template;

public record MinimumLenientRemeasurementWindowAdjuster(double minimum) implements LenientRemeasurementWindowFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientRemeasurementWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
