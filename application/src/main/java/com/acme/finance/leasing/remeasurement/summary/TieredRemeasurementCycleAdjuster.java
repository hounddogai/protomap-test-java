package com.acme.finance.leasing.remeasurement.summary;

import java.util.List;

public record TieredRemeasurementCycleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RemeasurementCycleAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RemeasurementCycle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
