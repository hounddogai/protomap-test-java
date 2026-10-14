package com.acme.finance.closeops.consolidation.allocation;

import java.util.Map;

public record TitleFallbackConsolidationAllocationAdjuster(
        Map<String, Double> factors) implements FallbackConsolidationAllocationModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(FallbackConsolidationAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
