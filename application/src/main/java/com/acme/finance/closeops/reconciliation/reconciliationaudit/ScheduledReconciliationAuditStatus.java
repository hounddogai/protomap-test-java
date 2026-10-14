package com.acme.finance.closeops.reconciliation.reconciliationaudit;

/** Where a scheduled reconciliation audit is in its life cycle. */
public enum ScheduledReconciliationAuditStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ScheduledReconciliationAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
