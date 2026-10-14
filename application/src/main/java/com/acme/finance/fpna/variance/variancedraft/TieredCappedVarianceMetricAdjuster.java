package com.acme.finance.fpna.variance.variancedraft;

import java.util.List;

public record TieredCappedVarianceMetricAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CappedVarianceMetricAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CappedVarianceMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
