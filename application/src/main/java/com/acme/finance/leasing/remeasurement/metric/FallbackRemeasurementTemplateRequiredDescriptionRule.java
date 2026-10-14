package com.acme.finance.leasing.remeasurement.metric;

import java.util.ArrayList;
import java.util.List;

public record FallbackRemeasurementTemplateRequiredDescriptionRule(
        String message) implements FallbackRemeasurementTemplateRule {
    @Override
    public List<String> check(FallbackRemeasurementTemplate item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
