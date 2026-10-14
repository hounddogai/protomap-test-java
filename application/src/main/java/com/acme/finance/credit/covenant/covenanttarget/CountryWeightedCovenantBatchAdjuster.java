package com.acme.finance.credit.covenant.covenanttarget;

import java.util.Map;

public record CountryWeightedCovenantBatchAdjuster(Map<String, Double> factors) implements WeightedCovenantBatchFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(WeightedCovenantBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
