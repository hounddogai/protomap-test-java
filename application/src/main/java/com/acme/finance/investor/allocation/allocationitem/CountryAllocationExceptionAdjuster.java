package com.acme.finance.investor.allocation.allocationitem;

import java.util.Map;

public record CountryAllocationExceptionAdjuster(Map<String, Double> factors) implements AllocationExceptionFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(AllocationException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
