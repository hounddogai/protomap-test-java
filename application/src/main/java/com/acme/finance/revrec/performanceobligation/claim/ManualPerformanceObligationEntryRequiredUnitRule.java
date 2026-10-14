package com.acme.finance.revrec.performanceobligation.claim;

import java.util.ArrayList;
import java.util.List;

public record ManualPerformanceObligationEntryRequiredUnitRule(
        String message) implements ManualPerformanceObligationEntryRule {
    @Override
    public List<String> check(ManualPerformanceObligationEntry item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
