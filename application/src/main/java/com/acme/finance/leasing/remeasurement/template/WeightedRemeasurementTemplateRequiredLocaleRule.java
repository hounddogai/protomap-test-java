package com.acme.finance.leasing.remeasurement.template;

import java.util.ArrayList;
import java.util.List;

public record WeightedRemeasurementTemplateRequiredLocaleRule(
        String message) implements WeightedRemeasurementTemplateRule {
    @Override
    public List<String> check(WeightedRemeasurementTemplate item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
