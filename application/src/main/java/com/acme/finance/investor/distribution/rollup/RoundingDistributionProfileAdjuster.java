package com.acme.finance.investor.distribution.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDistributionProfileAdjuster(double step) implements DistributionProfileStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DistributionProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
