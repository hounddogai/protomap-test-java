package com.acme.finance.closeops.reconciliation.bundle;

/** Where a legacy reconciliation audit is in its life cycle. */
public enum LegacyReconciliationAuditStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LegacyReconciliationAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
