package com.acme.finance.investor.distribution.target;

import java.util.List;

public record TieredFallbackDistributionVarianceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements FallbackDistributionVarianceModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FallbackDistributionVariance item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
