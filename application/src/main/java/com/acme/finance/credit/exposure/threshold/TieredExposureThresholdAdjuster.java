package com.acme.finance.credit.exposure.threshold;

import java.util.List;

public record TieredExposureThresholdAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ExposureThresholdFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ExposureThreshold item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
