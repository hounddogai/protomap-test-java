package com.acme.finance.investor.allocation.item;

import java.util.Map;

public record NameAllocationItemAdjuster(Map<String, Double> factors) implements AllocationItemFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(AllocationItem item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
