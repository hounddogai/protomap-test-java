package com.acme.finance.leasing.remeasurement.summary;

import java.util.List;

public record TieredPendingRemeasurementRollupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingRemeasurementRollupModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingRemeasurementRollup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
