package com.acme.finance.investor.allocation.snapshot;

import java.util.Map;

public record NameStrictAllocationRuleAdjuster(Map<String, Double> factors) implements StrictAllocationRuleModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(StrictAllocationRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
