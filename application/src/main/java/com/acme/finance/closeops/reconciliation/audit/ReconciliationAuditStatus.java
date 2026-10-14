package com.acme.finance.closeops.reconciliation.audit;

/** Where a reconciliation audit is in its life cycle. */
public enum ReconciliationAuditStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    ReconciliationAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
