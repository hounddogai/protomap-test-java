package com.acme.finance.leasing.remeasurement.mapping;

public record CapRollingRemeasurementMappingAdjuster(double cap) implements RollingRemeasurementMappingAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingRemeasurementMapping item, double value) {
        return Math.min(value, cap);
    }
}
