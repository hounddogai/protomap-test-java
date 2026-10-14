package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRemeasurementClaimAdjuster(double step) implements RemeasurementClaimStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RemeasurementClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
