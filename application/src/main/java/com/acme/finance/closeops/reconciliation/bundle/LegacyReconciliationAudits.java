package com.acme.finance.closeops.reconciliation.bundle;

public final class LegacyReconciliationAudits {
    private LegacyReconciliationAudits() {}

    /** Starts a legacy reconciliation audit in status proposed. */
    public static LegacyReconciliationAudit newLegacyReconciliationAudit(String code, String title) {
        return new LegacyReconciliationAudit(
                code,
                title,
                0,
                0,
                "",
                "",
                "",
                0,
                0.0,
                LegacyReconciliationAuditStatus.PROPOSED);
    }
}
