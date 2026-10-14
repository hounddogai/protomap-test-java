package com.acme.finance.revrec.performanceobligation.allocation;

import java.util.ArrayList;
import java.util.List;

public record RollingPerformanceObligationThresholdCodeLengthRule(
        int maxLength) implements RollingPerformanceObligationThresholdRule {
    @Override
    public List<String> check(RollingPerformanceObligationThreshold item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
