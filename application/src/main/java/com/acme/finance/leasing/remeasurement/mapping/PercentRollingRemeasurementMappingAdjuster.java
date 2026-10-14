package com.acme.finance.leasing.remeasurement.mapping;

public record PercentRollingRemeasurementMappingAdjuster(
        double percent) implements RollingRemeasurementMappingAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingRemeasurementMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
