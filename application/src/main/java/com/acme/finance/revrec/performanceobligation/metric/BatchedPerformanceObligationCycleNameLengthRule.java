package com.acme.finance.revrec.performanceobligation.metric;

import java.util.ArrayList;
import java.util.List;

public record BatchedPerformanceObligationCycleNameLengthRule(
        int maxLength) implements BatchedPerformanceObligationCycleRule {
    @Override
    public List<String> check(BatchedPerformanceObligationCycle item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
