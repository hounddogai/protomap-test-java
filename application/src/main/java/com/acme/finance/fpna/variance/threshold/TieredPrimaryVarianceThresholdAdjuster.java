package com.acme.finance.fpna.variance.threshold;

import java.util.List;

public record TieredPrimaryVarianceThresholdAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryVarianceThresholdModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryVarianceThreshold item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
