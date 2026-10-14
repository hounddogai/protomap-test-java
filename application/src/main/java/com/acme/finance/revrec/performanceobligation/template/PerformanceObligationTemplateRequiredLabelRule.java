package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationTemplateRequiredLabelRule(
        String message) implements PerformanceObligationTemplateRule {
    @Override
    public List<String> check(PerformanceObligationTemplate item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
