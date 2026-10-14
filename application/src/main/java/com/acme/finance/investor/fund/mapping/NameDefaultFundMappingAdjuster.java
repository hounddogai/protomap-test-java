package com.acme.finance.investor.fund.mapping;

import java.util.Map;

public record NameDefaultFundMappingAdjuster(Map<String, Double> factors) implements DefaultFundMappingStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(DefaultFundMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
