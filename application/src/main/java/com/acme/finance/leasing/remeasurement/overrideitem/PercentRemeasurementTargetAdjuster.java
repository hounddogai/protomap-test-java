package com.acme.finance.leasing.remeasurement.overrideitem;

public record PercentRemeasurementTargetAdjuster(double percent) implements RemeasurementTargetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RemeasurementTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
