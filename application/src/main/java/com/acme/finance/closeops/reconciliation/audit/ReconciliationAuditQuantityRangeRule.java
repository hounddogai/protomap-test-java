package com.acme.finance.closeops.reconciliation.audit;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationAuditQuantityRangeRule(int min, int max) implements ReconciliationAuditRule {
    @Override
    public List<String> check(ReconciliationAudit item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
