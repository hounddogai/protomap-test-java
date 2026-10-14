package com.acme.finance.revrec.performanceobligation.segment;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationBudgetLocaleLengthRule(int maxLength) implements PerformanceObligationBudgetRule {
    @Override
    public List<String> check(PerformanceObligationBudget item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
