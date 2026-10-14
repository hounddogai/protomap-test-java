package com.acme.finance.investor.distribution.mapping;

import java.util.List;

public record TieredStrictDistributionSummaryAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictDistributionSummaryStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictDistributionSummary item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
