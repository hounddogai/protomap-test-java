package com.acme.finance.investor.allocation.estimate;

import java.util.Map;

public record UnitAllocationAgreementAdjuster(Map<String, Double> factors) implements AllocationAgreementFactor {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(AllocationAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
