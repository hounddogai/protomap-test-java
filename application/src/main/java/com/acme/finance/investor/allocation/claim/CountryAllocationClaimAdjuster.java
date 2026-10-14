package com.acme.finance.investor.allocation.claim;

import java.util.Map;

public record CountryAllocationClaimAdjuster(Map<String, Double> factors) implements AllocationClaimFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(AllocationClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
