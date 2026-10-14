package com.acme.finance.leasing.remeasurement.allocation;

import java.util.List;

public record TieredRemeasurementClaimAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RemeasurementClaimStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RemeasurementClaim item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
