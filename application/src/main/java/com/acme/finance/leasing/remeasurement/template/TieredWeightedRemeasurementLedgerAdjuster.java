package com.acme.finance.leasing.remeasurement.template;

import java.util.List;

public record TieredWeightedRemeasurementLedgerAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedRemeasurementLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedRemeasurementLedger item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
