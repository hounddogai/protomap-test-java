package com.acme.finance.taxops.withholding.manifest;

import java.util.List;

public record TieredAdaptiveWithholdingThresholdAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AdaptiveWithholdingThresholdFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AdaptiveWithholdingThreshold item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
