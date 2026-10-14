package com.acme.finance.investor.distribution.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingDistributionOverrideAdjuster(double step) implements PendingDistributionOverrideStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingDistributionOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
