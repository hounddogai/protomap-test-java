package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;
import java.util.List;

public record FallbackReconciliationDraftRequiredLabelRule(String message) implements FallbackReconciliationDraftRule {
    @Override
    public List<String> check(FallbackReconciliationDraft item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
