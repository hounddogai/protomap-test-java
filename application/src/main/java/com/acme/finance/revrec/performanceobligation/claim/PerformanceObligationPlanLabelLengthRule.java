package com.acme.finance.revrec.performanceobligation.claim;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationPlanLabelLengthRule(int maxLength) implements PerformanceObligationPlanRule {
    @Override
    public List<String> check(PerformanceObligationPlan item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
