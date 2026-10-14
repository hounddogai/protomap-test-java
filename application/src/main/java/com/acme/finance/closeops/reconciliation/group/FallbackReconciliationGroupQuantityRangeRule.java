package com.acme.finance.closeops.reconciliation.group;

import java.util.ArrayList;
import java.util.List;

public record FallbackReconciliationGroupQuantityRangeRule(
        int min,
        int max) implements FallbackReconciliationGroupRule {
    @Override
    public List<String> check(FallbackReconciliationGroup item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
