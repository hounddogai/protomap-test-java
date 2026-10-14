package com.acme.finance.investor.distribution.claim;

import java.util.List;

public record TieredDistributionOverrideAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DistributionOverrideStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DistributionOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
