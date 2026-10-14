package com.acme.finance.closeops.reconciliation.reservation;

/** Where a reconciliation allocation is in its life cycle. */
public enum ReconciliationAllocationStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ReconciliationAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
