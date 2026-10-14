package com.acme.finance.revrec.billing.allocation;

import java.util.Map;

public record CountryBillingAllocationAdjuster(Map<String, Double> factors) implements BillingAllocationStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(BillingAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
