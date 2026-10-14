package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationTemplatePhoneLengthRule(int maxLength) implements PerformanceObligationTemplateRule {
    @Override
    public List<String> check(PerformanceObligationTemplate item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
