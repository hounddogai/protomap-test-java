package com.acme.finance.leasing.remeasurement.template;

public record PercentLenientRemeasurementWindowAdjuster(double percent) implements LenientRemeasurementWindowFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientRemeasurementWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
