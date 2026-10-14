package com.acme.finance.credit.limitbreach.estimate;

import java.util.List;

public record TieredStrictLimitBreachEstimateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictLimitBreachEstimateStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictLimitBreachEstimate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
