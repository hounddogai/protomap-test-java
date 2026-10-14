package com.acme.finance.closeops.reconciliation.metric;

/** Where a reconciliation override is in its life cycle. */
public enum ReconciliationOverrideStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ReconciliationOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
