package com.acme.finance.leasing.remeasurement.mapping;

public record MinimumRollingRemeasurementMappingAdjuster(
        double minimum) implements RollingRemeasurementMappingAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingRemeasurementMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
