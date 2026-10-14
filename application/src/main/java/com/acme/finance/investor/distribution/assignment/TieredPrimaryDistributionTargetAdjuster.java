package com.acme.finance.investor.distribution.assignment;

import java.util.List;

public record TieredPrimaryDistributionTargetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryDistributionTargetStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryDistributionTarget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
