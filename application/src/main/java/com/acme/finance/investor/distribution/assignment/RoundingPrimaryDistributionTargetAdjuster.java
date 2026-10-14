package com.acme.finance.investor.distribution.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryDistributionTargetAdjuster(double step) implements PrimaryDistributionTargetStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryDistributionTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
