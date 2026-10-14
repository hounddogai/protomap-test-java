package com.acme.finance.investor.distribution.assignment;

public record MinimumStrictDistributionAssignmentAdjuster(
        double minimum) implements StrictDistributionAssignmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictDistributionAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
