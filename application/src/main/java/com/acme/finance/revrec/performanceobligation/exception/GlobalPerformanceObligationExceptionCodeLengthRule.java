package com.acme.finance.revrec.performanceobligation.exception;

import java.util.ArrayList;
import java.util.List;

public record GlobalPerformanceObligationExceptionCodeLengthRule(
        int maxLength) implements GlobalPerformanceObligationExceptionRule {
    @Override
    public List<String> check(GlobalPerformanceObligationException item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
