package com.acme.finance.closeops.reconciliation.bundle;

import java.util.ArrayList;
import java.util.List;

public record LegacyReconciliationAuditVersionRangeRule(int min, int max) implements LegacyReconciliationAuditRule {
    @Override
    public List<String> check(LegacyReconciliationAudit item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
