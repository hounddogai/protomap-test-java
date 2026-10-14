package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.List;

public record StrictPerformanceObligationPlanCodeLengthRule(
        int maxLength) implements StrictPerformanceObligationPlanRule {
    @Override
    public List<String> check(StrictPerformanceObligationPlan item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
