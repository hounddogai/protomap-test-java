package com.acme.finance.closeops.reconciliation.threshold;

/** Where a scheduled reconciliation cycle is in its life cycle. */
public enum ScheduledReconciliationCycleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduledReconciliationCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
