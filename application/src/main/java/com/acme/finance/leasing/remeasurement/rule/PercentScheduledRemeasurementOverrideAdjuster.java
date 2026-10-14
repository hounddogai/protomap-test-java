package com.acme.finance.leasing.remeasurement.rule;

public record PercentScheduledRemeasurementOverrideAdjuster(
        double percent) implements ScheduledRemeasurementOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledRemeasurementOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
