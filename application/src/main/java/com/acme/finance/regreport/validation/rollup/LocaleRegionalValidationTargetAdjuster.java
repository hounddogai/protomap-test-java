package com.acme.finance.regreport.validation.rollup;

import java.util.Map;

public record LocaleRegionalValidationTargetAdjuster(
        Map<String, Double> factors) implements RegionalValidationTargetStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(RegionalValidationTarget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
