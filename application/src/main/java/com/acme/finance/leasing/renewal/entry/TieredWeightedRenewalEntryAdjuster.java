package com.acme.finance.leasing.renewal.entry;

import java.util.List;

public record TieredWeightedRenewalEntryAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedRenewalEntryFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedRenewalEntry item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
