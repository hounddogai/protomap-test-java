package com.acme.finance.revrec.performanceobligation.cycle;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationCycleTitleLengthRule(int maxLength) implements PerformanceObligationCycleRule {
    @Override
    public List<String> check(PerformanceObligationCycle item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
