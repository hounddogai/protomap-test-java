package com.acme.finance.regreport.template.policy;

import java.util.Map;

public record CategoryFallbackTemplateAllocationAdjuster(
        Map<String, Double> factors) implements FallbackTemplateAllocationFactor {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(FallbackTemplateAllocation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
