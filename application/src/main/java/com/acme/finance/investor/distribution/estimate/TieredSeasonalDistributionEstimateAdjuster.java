package com.acme.finance.investor.distribution.estimate;

import java.util.List;

public record TieredSeasonalDistributionEstimateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalDistributionEstimateModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalDistributionEstimate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
