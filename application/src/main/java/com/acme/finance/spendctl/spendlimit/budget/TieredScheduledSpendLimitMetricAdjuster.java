package com.acme.finance.spendctl.spendlimit.budget;

import java.util.List;

public record TieredScheduledSpendLimitMetricAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledSpendLimitMetricFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledSpendLimitMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
