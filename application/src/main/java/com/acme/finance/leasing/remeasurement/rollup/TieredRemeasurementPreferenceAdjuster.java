package com.acme.finance.leasing.remeasurement.rollup;

import java.util.List;

public record TieredRemeasurementPreferenceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RemeasurementPreferenceStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RemeasurementPreference item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
