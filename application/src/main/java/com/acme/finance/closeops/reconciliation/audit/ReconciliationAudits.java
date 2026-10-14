package com.acme.finance.closeops.reconciliation.audit;

public final class ReconciliationAudits {
    private ReconciliationAudits() {}

    /** Starts a reconciliation audit in status created. */
    public static ReconciliationAudit newReconciliationAudit(String code, String title) {
        return new ReconciliationAudit(
                code,
                title,
                "",
                0,
                0.0,
                0.0,
                0,
                "",
                0,
                false,
                0.0,
                ReconciliationAuditStatus.CREATED);
    }
}
