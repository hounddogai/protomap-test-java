package com.acme.finance.leasing.remeasurement.allocation;

import java.util.List;

public record TieredRemeasurementAllocationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RemeasurementAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RemeasurementAllocation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
