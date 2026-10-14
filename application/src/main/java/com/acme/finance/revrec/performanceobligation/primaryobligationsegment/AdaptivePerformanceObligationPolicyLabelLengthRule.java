package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePerformanceObligationPolicyLabelLengthRule(
        int maxLength) implements AdaptivePerformanceObligationPolicyRule {
    @Override
    public List<String> check(AdaptivePerformanceObligationPolicy item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
