package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackDistributionVarianceAdjuster(
        double step) implements FallbackDistributionVarianceModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackDistributionVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
