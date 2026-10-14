package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.List;

public record TieredAllocationRecordAdjuster(List<Double> bounds, List<Double> rates) implements AllocationRecordStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AllocationRecord item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
