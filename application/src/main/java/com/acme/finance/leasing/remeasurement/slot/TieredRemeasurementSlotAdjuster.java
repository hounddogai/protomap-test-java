package com.acme.finance.leasing.remeasurement.slot;

import java.util.List;

public record TieredRemeasurementSlotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RemeasurementSlotStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RemeasurementSlot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
