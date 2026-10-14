package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationDigestRequiredLabelRule(String message) implements ReconciliationDigestRule {
    @Override
    public List<String> check(ReconciliationDigest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
