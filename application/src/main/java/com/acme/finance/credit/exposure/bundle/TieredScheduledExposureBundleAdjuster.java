package com.acme.finance.credit.exposure.bundle;

import java.util.List;

public record TieredScheduledExposureBundleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ScheduledExposureBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduledExposureBundle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
