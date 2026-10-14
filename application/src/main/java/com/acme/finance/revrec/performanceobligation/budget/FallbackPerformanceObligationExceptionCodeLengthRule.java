package com.acme.finance.revrec.performanceobligation.budget;

import java.util.ArrayList;
import java.util.List;

public record FallbackPerformanceObligationExceptionCodeLengthRule(
        int maxLength) implements FallbackPerformanceObligationExceptionRule {
    @Override
    public List<String> check(FallbackPerformanceObligationException item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
