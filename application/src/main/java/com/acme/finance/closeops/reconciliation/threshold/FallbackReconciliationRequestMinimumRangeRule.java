package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;
import java.util.List;

public record FallbackReconciliationRequestMinimumRangeRule(
        double min,
        double max) implements FallbackReconciliationRequestRule {
    @Override
    public List<String> check(FallbackReconciliationRequest item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
