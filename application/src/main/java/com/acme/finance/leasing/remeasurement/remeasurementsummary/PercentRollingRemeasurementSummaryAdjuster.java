package com.acme.finance.leasing.remeasurement.remeasurementsummary;

public record PercentRollingRemeasurementSummaryAdjuster(
        double percent) implements RollingRemeasurementSummaryModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingRemeasurementSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
