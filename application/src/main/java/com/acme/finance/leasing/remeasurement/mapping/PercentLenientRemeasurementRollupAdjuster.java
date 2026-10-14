package com.acme.finance.leasing.remeasurement.mapping;

public record PercentLenientRemeasurementRollupAdjuster(double percent) implements LenientRemeasurementRollupModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientRemeasurementRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
