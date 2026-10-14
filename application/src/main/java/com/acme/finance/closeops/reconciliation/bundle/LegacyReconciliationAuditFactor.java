package com.acme.finance.closeops.reconciliation.bundle;

/** One step of the legacy reconciliation audit calculation. */
public interface LegacyReconciliationAuditFactor {
    String describe();

    double adjust(LegacyReconciliationAudit item, double value);
}
