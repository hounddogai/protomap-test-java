package com.acme.finance.leasing.remeasurement.remeasurementsummary;

public record CapRollingRemeasurementSummaryAdjuster(double cap) implements RollingRemeasurementSummaryModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingRemeasurementSummary item, double value) {
        return Math.min(value, cap);
    }
}
