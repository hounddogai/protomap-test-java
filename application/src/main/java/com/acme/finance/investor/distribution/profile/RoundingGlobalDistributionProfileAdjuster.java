package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalDistributionProfileAdjuster(double step) implements GlobalDistributionProfileStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalDistributionProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
