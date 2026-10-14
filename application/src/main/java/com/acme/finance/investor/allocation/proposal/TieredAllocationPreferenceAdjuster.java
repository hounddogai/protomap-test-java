package com.acme.finance.investor.allocation.proposal;

import java.util.List;

public record TieredAllocationPreferenceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AllocationPreferenceFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AllocationPreference item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
