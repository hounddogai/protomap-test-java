package com.acme.finance.investor.distribution.proposal;

public record MinimumDistributionMilestoneAdjuster(double minimum) implements DistributionMilestoneFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DistributionMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
