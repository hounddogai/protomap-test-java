package com.acme.finance.revrec.performanceobligation.entry;

import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationEntryRequiredNameRule(String message) implements PerformanceObligationEntryRule {
    @Override
    public List<String> check(PerformanceObligationEntry item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
