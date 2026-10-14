package com.acme.finance.investor.distribution.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDistributionTargetAdjuster(double step) implements DistributionTargetStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DistributionTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
