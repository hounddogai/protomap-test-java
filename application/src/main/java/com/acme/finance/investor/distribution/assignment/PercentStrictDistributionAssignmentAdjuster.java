package com.acme.finance.investor.distribution.assignment;

public record PercentStrictDistributionAssignmentAdjuster(
        double percent) implements StrictDistributionAssignmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictDistributionAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
