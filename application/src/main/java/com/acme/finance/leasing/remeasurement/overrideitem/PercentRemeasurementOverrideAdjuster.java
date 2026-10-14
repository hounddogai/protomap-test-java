package com.acme.finance.leasing.remeasurement.overrideitem;

public record PercentRemeasurementOverrideAdjuster(double percent) implements RemeasurementOverrideFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RemeasurementOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
