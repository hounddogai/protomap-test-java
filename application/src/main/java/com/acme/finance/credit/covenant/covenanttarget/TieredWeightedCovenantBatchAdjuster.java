package com.acme.finance.credit.covenant.covenanttarget;

import java.util.List;

public record TieredWeightedCovenantBatchAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedCovenantBatchFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedCovenantBatch item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
