package com.acme.finance.revrec.performanceobligation.adjustment;

import java.util.List;

public record TieredScheduledPerformanceObligationAdjustmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledPerformanceObligationAdjustmentStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledPerformanceObligationAdjustment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
