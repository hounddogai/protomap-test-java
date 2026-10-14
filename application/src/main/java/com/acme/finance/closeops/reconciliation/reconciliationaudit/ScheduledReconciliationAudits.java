package com.acme.finance.closeops.reconciliation.reconciliationaudit;

public final class ScheduledReconciliationAudits {
    private ScheduledReconciliationAudits() {}

    /** Starts a scheduled reconciliation audit in status requested. */
    public static ScheduledReconciliationAudit newScheduledReconciliationAudit(String code, String name) {
        return new ScheduledReconciliationAudit(
                code,
                name,
                0.0,
                0.0,
                "",
                0.0,
                0.0,
                0,
                ScheduledReconciliationAuditStatus.REQUESTED);
    }
}
