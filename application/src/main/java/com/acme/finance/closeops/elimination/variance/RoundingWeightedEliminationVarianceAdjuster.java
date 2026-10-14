package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedEliminationVarianceAdjuster(double step) implements WeightedEliminationVarianceStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedEliminationVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
