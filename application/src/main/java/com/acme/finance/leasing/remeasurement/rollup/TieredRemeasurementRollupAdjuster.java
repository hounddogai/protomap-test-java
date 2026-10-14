package com.acme.finance.leasing.remeasurement.rollup;

import java.util.List;

public record TieredRemeasurementRollupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RemeasurementRollupAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RemeasurementRollup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
