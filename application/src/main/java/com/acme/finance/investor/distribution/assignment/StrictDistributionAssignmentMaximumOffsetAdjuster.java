package com.acme.finance.investor.distribution.assignment;

public record StrictDistributionAssignmentMaximumOffsetAdjuster(
        double weight) implements StrictDistributionAssignmentFactor {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(StrictDistributionAssignment item, double value) {
        return value + item.getMaximum() * weight;
    }
}
