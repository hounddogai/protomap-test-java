package com.acme.finance.revrec.performanceobligation.claim;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationPlanCodeLengthRule(int maxLength) implements PerformanceObligationPlanRule {
    @Override
    public List<String> check(PerformanceObligationPlan item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
