package com.acme.finance.leasing.remeasurement.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingRemeasurementRollupAdjuster(double step) implements PendingRemeasurementRollupModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingRemeasurementRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
