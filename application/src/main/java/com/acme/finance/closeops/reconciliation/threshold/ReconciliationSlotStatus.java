package com.acme.finance.closeops.reconciliation.threshold;

/** Where a reconciliation slot is in its life cycle. */
public enum ReconciliationSlotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ReconciliationSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
