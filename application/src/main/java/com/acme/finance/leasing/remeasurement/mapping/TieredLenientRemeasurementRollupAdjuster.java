package com.acme.finance.leasing.remeasurement.mapping;

import java.util.List;

public record TieredLenientRemeasurementRollupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientRemeasurementRollupModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientRemeasurementRollup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
