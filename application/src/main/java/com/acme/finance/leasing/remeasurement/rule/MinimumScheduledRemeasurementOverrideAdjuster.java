package com.acme.finance.leasing.remeasurement.rule;

public record MinimumScheduledRemeasurementOverrideAdjuster(
        double minimum) implements ScheduledRemeasurementOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledRemeasurementOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
