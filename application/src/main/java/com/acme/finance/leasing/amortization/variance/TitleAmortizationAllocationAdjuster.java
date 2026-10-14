package com.acme.finance.leasing.amortization.variance;

import java.util.Map;

public record TitleAmortizationAllocationAdjuster(Map<String, Double> factors) implements AmortizationAllocationStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(AmortizationAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
