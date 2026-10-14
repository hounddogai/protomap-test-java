package com.acme.finance.revrec.performanceobligation.metric;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationMetricCodeLengthRule(int maxLength) implements PerformanceObligationMetricRule {
    @Override
    public List<String> check(PerformanceObligationMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
