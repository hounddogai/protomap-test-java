package com.acme.finance.investor.allocation.profile;

import java.util.List;

public record TieredAllocationDraftAdjuster(List<Double> bounds, List<Double> rates) implements AllocationDraftFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AllocationDraft item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
