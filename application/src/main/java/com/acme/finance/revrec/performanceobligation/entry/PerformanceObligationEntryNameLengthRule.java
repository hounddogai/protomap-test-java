package com.acme.finance.revrec.performanceobligation.entry;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationEntryNameLengthRule(int maxLength) implements PerformanceObligationEntryRule {
    @Override
    public List<String> check(PerformanceObligationEntry item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
