package com.acme.finance.revrec.performanceobligation.obligationcycle;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationPolicyRequiredCodeRule(String message) implements PerformanceObligationPolicyRule {
    @Override
    public List<String> check(PerformanceObligationPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
