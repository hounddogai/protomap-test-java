package com.acme.finance.closeops.reconciliation.metric;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationOverrideRequiredLabelRule(String message) implements ReconciliationOverrideRule {
    @Override
    public List<String> check(ReconciliationOverride item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
