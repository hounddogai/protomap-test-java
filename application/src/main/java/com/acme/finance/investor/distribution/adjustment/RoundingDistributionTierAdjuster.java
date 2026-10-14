package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDistributionTierAdjuster(double step) implements DistributionTierStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DistributionTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
