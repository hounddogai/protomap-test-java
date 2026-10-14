package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingRemeasurementCheckpointAdjuster(
        double step) implements RollingRemeasurementCheckpointFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingRemeasurementCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
