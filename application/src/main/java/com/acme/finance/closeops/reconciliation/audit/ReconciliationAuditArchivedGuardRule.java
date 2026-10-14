package com.acme.finance.closeops.reconciliation.audit;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationAuditArchivedGuardRule(int limit) implements ReconciliationAuditRule {
    @Override
    public List<String> check(ReconciliationAudit item) {
        if (item.isArchived() && item.getQuantity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("quantity %s exceeds %s while archived", item.getQuantity(), limit)));
        }
        return new ArrayList<>();
    }
}
