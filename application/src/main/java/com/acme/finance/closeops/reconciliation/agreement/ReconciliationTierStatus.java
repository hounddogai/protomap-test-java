package com.acme.finance.closeops.reconciliation.agreement;

/** Where a reconciliation tier is in its life cycle. */
public enum ReconciliationTierStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ReconciliationTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
