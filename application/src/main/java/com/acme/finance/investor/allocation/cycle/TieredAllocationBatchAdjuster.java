package com.acme.finance.investor.allocation.cycle;

import java.util.List;

public record TieredAllocationBatchAdjuster(List<Double> bounds, List<Double> rates) implements AllocationBatchFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AllocationBatch item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
