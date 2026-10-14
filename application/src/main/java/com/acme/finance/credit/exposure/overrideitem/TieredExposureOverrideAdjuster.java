package com.acme.finance.credit.exposure.overrideitem;

import java.util.List;

public record TieredExposureOverrideAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ExposureOverrideFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ExposureOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
