package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.List;

public record TieredPerformanceObligationPolicyAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PerformanceObligationPolicyStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PerformanceObligationPolicy item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
