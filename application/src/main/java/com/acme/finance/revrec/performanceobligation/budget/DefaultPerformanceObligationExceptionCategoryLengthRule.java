package com.acme.finance.revrec.performanceobligation.budget;

import java.util.ArrayList;
import java.util.List;

public record DefaultPerformanceObligationExceptionCategoryLengthRule(
        int maxLength) implements DefaultPerformanceObligationExceptionRule {
    @Override
    public List<String> check(DefaultPerformanceObligationException item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
