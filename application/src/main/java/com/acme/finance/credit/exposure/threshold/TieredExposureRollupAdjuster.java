package com.acme.finance.credit.exposure.threshold;

import java.util.List;

public record TieredExposureRollupAdjuster(List<Double> bounds, List<Double> rates) implements ExposureRollupFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ExposureRollup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
