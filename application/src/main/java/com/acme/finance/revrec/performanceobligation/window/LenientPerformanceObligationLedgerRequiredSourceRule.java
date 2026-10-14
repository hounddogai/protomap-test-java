package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.List;

public record LenientPerformanceObligationLedgerRequiredSourceRule(
        String message) implements LenientPerformanceObligationLedgerRule {
    @Override
    public List<String> check(LenientPerformanceObligationLedger item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
