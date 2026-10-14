package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDistributionMilestoneAdjuster(double step) implements DistributionMilestoneFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DistributionMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
