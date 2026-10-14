package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultEliminationVarianceAdjuster(double step) implements DefaultEliminationVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultEliminationVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
