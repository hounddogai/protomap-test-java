package com.acme.finance.leasing.remeasurement.rollup;

public record MinimumRemeasurementScheduleAdjuster(double minimum) implements RemeasurementScheduleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RemeasurementSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
