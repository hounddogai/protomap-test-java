package com.acme.finance.leasing.remeasurement.window;

public record MinimumCappedRemeasurementScheduleAdjuster(double minimum) implements CappedRemeasurementScheduleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedRemeasurementSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
