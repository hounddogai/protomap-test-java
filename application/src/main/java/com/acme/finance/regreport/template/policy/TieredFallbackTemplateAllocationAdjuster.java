package com.acme.finance.regreport.template.policy;

import java.util.List;

public record TieredFallbackTemplateAllocationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements FallbackTemplateAllocationFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FallbackTemplateAllocation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
