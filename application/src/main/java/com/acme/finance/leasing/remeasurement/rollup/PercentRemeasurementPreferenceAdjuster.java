package com.acme.finance.leasing.remeasurement.rollup;

public record PercentRemeasurementPreferenceAdjuster(double percent) implements RemeasurementPreferenceStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RemeasurementPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
