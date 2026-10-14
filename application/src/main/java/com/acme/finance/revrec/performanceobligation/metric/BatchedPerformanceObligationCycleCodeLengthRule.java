package com.acme.finance.revrec.performanceobligation.metric;

import java.util.ArrayList;
import java.util.List;

public record BatchedPerformanceObligationCycleCodeLengthRule(
        int maxLength) implements BatchedPerformanceObligationCycleRule {
    @Override
    public List<String> check(BatchedPerformanceObligationCycle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
