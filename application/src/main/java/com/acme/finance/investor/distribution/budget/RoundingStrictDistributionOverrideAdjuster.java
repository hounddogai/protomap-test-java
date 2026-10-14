package com.acme.finance.investor.distribution.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictDistributionOverrideAdjuster(double step) implements StrictDistributionOverrideFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictDistributionOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
