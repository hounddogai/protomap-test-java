package com.acme.finance.taxops.filing.allocation;

import java.util.Map;

public record CategoryCappedFilingAllocationAdjuster(
        Map<String, Double> factors) implements CappedFilingAllocationModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(CappedFilingAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
