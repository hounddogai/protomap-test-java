package com.acme.finance.credit.creditline.checkpoint;

import java.util.Map;

public record LocaleCreditLineAllocationAdjuster(Map<String, Double> factors) implements CreditLineAllocationStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(CreditLineAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
