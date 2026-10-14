package com.acme.finance.regreport.validation.target;

import java.util.Map;

public record LocaleValidationTierAdjuster(Map<String, Double> factors) implements ValidationTierFactor {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(ValidationTier item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
