package com.acme.finance.investor.allocation.item;

import java.util.Map;

public record SourceAllocationRuleAdjuster(Map<String, Double> factors) implements AllocationRuleStep {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(AllocationRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
