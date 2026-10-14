package com.acme.finance.investor.allocation.cycle;

import java.util.Map;

public record CountryAllocationBatchAdjuster(Map<String, Double> factors) implements AllocationBatchFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(AllocationBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
