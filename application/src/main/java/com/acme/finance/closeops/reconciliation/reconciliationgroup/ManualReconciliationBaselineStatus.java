package com.acme.finance.closeops.reconciliation.reconciliationgroup;

/** Where a manual reconciliation baseline is in its life cycle. */
public enum ManualReconciliationBaselineStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ManualReconciliationBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
