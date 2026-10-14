package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePerformanceObligationPolicyRequiredLabelRule(
        String message) implements AdaptivePerformanceObligationPolicyRule {
    @Override
    public List<String> check(AdaptivePerformanceObligationPolicy item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
