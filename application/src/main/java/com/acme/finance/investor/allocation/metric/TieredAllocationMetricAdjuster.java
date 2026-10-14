package com.acme.finance.investor.allocation.metric;

import java.util.List;

public record TieredAllocationMetricAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AllocationMetricModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AllocationMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
