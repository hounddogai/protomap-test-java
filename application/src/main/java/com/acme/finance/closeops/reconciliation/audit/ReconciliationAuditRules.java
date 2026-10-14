package com.acme.finance.closeops.reconciliation.audit;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationAuditRules {
    private ReconciliationAuditRules() {}

    public static ReconciliationAuditValidator defaultReconciliationAuditValidator() {
        return new ReconciliationAuditValidator(
                new ArrayList<>(List.of(
                        new ReconciliationAuditArchivedGuardRule(80),
                        new ReconciliationAuditCodeLengthRule(120),
                        new ReconciliationAuditAllowedTitleRule(new ArrayList<>(List.of("batched", "weighted"))),
                        new ReconciliationAuditQuantityRangeRule(16, 1000),
                        new ReconciliationAuditTitleLengthRule(255))));
    }
}
