package com.acme.finance.investor.distribution.assignment;

import java.util.List;

public record TieredStrictDistributionAssignmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictDistributionAssignmentFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictDistributionAssignment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
