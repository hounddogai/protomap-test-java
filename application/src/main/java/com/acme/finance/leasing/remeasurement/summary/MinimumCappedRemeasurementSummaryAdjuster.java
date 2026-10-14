package com.acme.finance.leasing.remeasurement.summary;

public record MinimumCappedRemeasurementSummaryAdjuster(double minimum) implements CappedRemeasurementSummaryModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedRemeasurementSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
