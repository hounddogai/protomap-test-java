package com.acme.finance.leasing.remeasurement.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRemeasurementPolicyAdjuster(double step) implements RemeasurementPolicyFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RemeasurementPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
