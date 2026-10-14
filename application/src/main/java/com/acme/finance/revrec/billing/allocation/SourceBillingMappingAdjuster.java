package com.acme.finance.revrec.billing.allocation;

import java.util.Map;

public record SourceBillingMappingAdjuster(Map<String, Double> factors) implements BillingMappingStep {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(BillingMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
