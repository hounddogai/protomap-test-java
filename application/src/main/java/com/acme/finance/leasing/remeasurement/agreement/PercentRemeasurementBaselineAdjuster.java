package com.acme.finance.leasing.remeasurement.agreement;

public record PercentRemeasurementBaselineAdjuster(double percent) implements RemeasurementBaselineFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RemeasurementBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
