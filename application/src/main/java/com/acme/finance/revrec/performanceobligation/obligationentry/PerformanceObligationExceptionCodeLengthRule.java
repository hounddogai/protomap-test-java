package com.acme.finance.revrec.performanceobligation.obligationentry;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationExceptionCodeLengthRule(
        int maxLength) implements PerformanceObligationExceptionRule {
    @Override
    public List<String> check(PerformanceObligationException item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
