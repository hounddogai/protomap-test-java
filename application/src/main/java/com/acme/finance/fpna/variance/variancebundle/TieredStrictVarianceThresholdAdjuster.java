package com.acme.finance.fpna.variance.variancebundle;

import java.util.List;

public record TieredStrictVarianceThresholdAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictVarianceThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictVarianceThreshold item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
