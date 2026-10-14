package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.List;

public record TieredRemeasurementOverrideAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RemeasurementOverrideFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RemeasurementOverride item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
