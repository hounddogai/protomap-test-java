package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingRemeasurementMappingAdjuster(double step) implements RollingRemeasurementMappingAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingRemeasurementMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
