package com.acme.finance.leasing.renewal.summary;

import java.util.Map;

public record CategoryRenewalAllocationAdjuster(Map<String, Double> factors) implements RenewalAllocationStep {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(RenewalAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
