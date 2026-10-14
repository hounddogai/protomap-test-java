package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import java.util.List;

public record TieredRollingRemeasurementSummaryAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RollingRemeasurementSummaryModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RollingRemeasurementSummary item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
