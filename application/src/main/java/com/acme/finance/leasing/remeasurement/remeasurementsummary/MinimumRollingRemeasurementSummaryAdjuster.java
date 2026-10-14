package com.acme.finance.leasing.remeasurement.remeasurementsummary;

public record MinimumRollingRemeasurementSummaryAdjuster(
        double minimum) implements RollingRemeasurementSummaryModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingRemeasurementSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
