package com.acme.finance.closeops.reconciliation.audit;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationPreferenceRequiredNameRule(String message) implements ReconciliationPreferenceRule {
    @Override
    public List<String> check(ReconciliationPreference item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
