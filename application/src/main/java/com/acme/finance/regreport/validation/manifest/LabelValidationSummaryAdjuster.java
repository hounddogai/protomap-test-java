package com.acme.finance.regreport.validation.manifest;

import java.util.Map;

public record LabelValidationSummaryAdjuster(Map<String, Double> factors) implements ValidationSummaryModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ValidationSummary item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
