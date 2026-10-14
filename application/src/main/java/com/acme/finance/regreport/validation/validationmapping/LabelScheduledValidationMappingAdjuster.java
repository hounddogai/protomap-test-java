package com.acme.finance.regreport.validation.validationmapping;

import java.util.Map;

public record LabelScheduledValidationMappingAdjuster(
        Map<String, Double> factors) implements ScheduledValidationMappingModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ScheduledValidationMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
