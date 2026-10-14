package com.acme.finance.revrec.performanceobligation.claim;

import java.util.ArrayList;
import java.util.List;

public record ManualPerformanceObligationEntryUnitLengthRule(
        int maxLength) implements ManualPerformanceObligationEntryRule {
    @Override
    public List<String> check(ManualPerformanceObligationEntry item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
