package com.acme.finance.closeops.reconciliation.cycle;

import java.util.ArrayList;
import java.util.List;

public record LenientReconciliationSummaryExpiresAtRangeRule(
        int min,
        int max) implements LenientReconciliationSummaryRule {
    @Override
    public List<String> check(LenientReconciliationSummary item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
