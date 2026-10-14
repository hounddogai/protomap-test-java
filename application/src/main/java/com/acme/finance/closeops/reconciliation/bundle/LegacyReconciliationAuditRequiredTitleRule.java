package com.acme.finance.closeops.reconciliation.bundle;

import java.util.ArrayList;
import java.util.List;

public record LegacyReconciliationAuditRequiredTitleRule(String message) implements LegacyReconciliationAuditRule {
    @Override
    public List<String> check(LegacyReconciliationAudit item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
