package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingVarianceSnapshotAdjuster(double step) implements VarianceSnapshotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(VarianceSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
