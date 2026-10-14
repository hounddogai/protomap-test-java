package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.List;

public record TieredCappedPerformanceObligationTierAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CappedPerformanceObligationTierModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CappedPerformanceObligationTier item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
