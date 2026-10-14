package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientRemeasurementRollupAdjuster(double step) implements LenientRemeasurementRollupModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientRemeasurementRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
