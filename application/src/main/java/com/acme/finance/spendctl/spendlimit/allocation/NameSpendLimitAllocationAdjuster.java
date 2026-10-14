package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.Map;

public record NameSpendLimitAllocationAdjuster(Map<String, Double> factors) implements SpendLimitAllocationFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(SpendLimitAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
