package com.acme.finance.closeops.reconciliation.bundle;

import java.util.ArrayList;
import java.util.List;

public record LenientReconciliationBaselineVersionRangeRule(
        int min,
        int max) implements LenientReconciliationBaselineRule {
    @Override
    public List<String> check(LenientReconciliationBaseline item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
