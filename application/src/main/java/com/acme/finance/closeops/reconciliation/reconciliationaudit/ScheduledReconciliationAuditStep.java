package com.acme.finance.closeops.reconciliation.reconciliationaudit;

/** One step of the scheduled reconciliation audit calculation. */
public interface ScheduledReconciliationAuditStep {
    String describe();

    double adjust(ScheduledReconciliationAudit item, double value);
}
