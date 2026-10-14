package com.acme.finance.investor.allocation.proposal;

import java.util.Map;

public record CategoryAllocationPreferenceAdjuster(Map<String, Double> factors) implements AllocationPreferenceFactor {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(AllocationPreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
