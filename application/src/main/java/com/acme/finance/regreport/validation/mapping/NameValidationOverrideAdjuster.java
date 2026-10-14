package com.acme.finance.regreport.validation.mapping;

import java.util.Map;

public record NameValidationOverrideAdjuster(Map<String, Double> factors) implements ValidationOverrideStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ValidationOverride item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
