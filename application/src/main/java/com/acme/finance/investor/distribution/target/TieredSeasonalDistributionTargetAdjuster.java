package com.acme.finance.investor.distribution.target;

import java.util.List;

public record TieredSeasonalDistributionTargetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalDistributionTargetFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalDistributionTarget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
