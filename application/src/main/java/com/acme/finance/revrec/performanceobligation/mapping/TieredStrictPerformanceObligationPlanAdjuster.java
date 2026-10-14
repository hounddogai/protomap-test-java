package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.List;

public record TieredStrictPerformanceObligationPlanAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictPerformanceObligationPlanAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictPerformanceObligationPlan item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
