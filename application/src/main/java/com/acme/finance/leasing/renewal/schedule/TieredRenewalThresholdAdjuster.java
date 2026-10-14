package com.acme.finance.leasing.renewal.schedule;

import java.util.List;

public record TieredRenewalThresholdAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RenewalThresholdFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RenewalThreshold item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
