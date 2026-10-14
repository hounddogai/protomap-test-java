package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationTemplateRequiredCodeRule(
        String message) implements PerformanceObligationTemplateRule {
    @Override
    public List<String> check(PerformanceObligationTemplate item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
