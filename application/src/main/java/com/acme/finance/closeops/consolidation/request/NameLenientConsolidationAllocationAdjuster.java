package com.acme.finance.closeops.consolidation.request;

import java.util.Map;

public record NameLenientConsolidationAllocationAdjuster(
        Map<String, Double> factors) implements LenientConsolidationAllocationModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(LenientConsolidationAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
