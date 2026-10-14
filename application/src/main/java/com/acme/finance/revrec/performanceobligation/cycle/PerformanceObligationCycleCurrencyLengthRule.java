package com.acme.finance.revrec.performanceobligation.cycle;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationCycleCurrencyLengthRule(int maxLength) implements PerformanceObligationCycleRule {
    @Override
    public List<String> check(PerformanceObligationCycle item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
