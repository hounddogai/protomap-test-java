package com.acme.finance.closeops.reconciliation.bundle;

import java.util.ArrayList;
import java.util.List;

public final class LegacyReconciliationAuditRules {
    private LegacyReconciliationAuditRules() {}

    public static LegacyReconciliationAuditValidator defaultLegacyReconciliationAuditValidator() {
        return new LegacyReconciliationAuditValidator(
                new ArrayList<>(List.of(
                        new LegacyReconciliationAuditRequiredTitleRule("legacy reconciliation audit needs this field"),
                        new LegacyReconciliationAuditCodeLengthRule(3600),
                        new LegacyReconciliationAuditChannelLengthRule(16),
                        new LegacyReconciliationAuditChecksumLengthRule(3600),
                        new LegacyReconciliationAuditVersionRangeRule(16, 255),
                        new LegacyReconciliationAuditTitleLengthRule(32))));
    }
}
