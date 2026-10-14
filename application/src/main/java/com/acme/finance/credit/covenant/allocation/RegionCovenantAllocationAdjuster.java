package com.acme.finance.credit.covenant.allocation;

import java.util.Map;

public record RegionCovenantAllocationAdjuster(Map<String, Double> factors) implements CovenantAllocationAdjuster {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(CovenantAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
