package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePerformanceObligationPolicyRequiredCodeRule(
        String message) implements AdaptivePerformanceObligationPolicyRule {
    @Override
    public List<String> check(AdaptivePerformanceObligationPolicy item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
