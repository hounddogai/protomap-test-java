package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record LenientReconciliationPreferenceRequiredNameRule(
        String message) implements LenientReconciliationPreferenceRule {
    @Override
    public List<String> check(LenientReconciliationPreference item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
