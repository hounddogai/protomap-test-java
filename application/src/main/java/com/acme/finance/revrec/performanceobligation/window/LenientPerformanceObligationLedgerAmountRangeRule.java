package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.List;

public record LenientPerformanceObligationLedgerAmountRangeRule(
        double min,
        double max) implements LenientPerformanceObligationLedgerRule {
    @Override
    public List<String> check(LenientPerformanceObligationLedger item) {
        double value = item.getAmount();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("amount %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
