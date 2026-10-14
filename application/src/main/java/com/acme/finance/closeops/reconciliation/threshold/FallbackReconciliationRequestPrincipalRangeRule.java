package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;
import java.util.List;

public record FallbackReconciliationRequestPrincipalRangeRule(
        double min,
        double max) implements FallbackReconciliationRequestRule {
    @Override
    public List<String> check(FallbackReconciliationRequest item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
