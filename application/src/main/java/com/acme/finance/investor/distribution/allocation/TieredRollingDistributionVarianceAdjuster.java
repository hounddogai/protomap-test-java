package com.acme.finance.investor.distribution.allocation;

import java.util.List;

public record TieredRollingDistributionVarianceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingDistributionVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingDistributionVariance item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
