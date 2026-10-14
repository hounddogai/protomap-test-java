package com.acme.finance.leasing.remeasurement.adjustment;

public record MinimumTieredRemeasurementMetricAdjuster(double minimum) implements TieredRemeasurementMetricModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredRemeasurementMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
