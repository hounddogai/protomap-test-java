package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationRollupUnitLengthRule(int maxLength) implements PerformanceObligationRollupRule {
    @Override
    public List<String> check(PerformanceObligationRollup item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
