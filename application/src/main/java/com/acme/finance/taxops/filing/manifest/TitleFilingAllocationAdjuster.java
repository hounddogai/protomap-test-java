package com.acme.finance.taxops.filing.manifest;

import java.util.Map;

public record TitleFilingAllocationAdjuster(Map<String, Double> factors) implements FilingAllocationAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(FilingAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
