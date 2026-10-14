package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.List;

public record StrictPerformanceObligationPlanTitleLengthRule(
        int maxLength) implements StrictPerformanceObligationPlanRule {
    @Override
    public List<String> check(StrictPerformanceObligationPlan item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
