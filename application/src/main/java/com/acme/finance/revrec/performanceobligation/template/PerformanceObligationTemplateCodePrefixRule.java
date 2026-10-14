package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PerformanceObligationTemplateCodePrefixRule(String prefix) implements PerformanceObligationTemplateRule {
    @Override
    public List<String> check(PerformanceObligationTemplate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
