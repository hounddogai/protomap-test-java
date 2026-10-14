package com.acme.finance.closeops.reconciliation.checkpoint;

/** Where a seasonal reconciliation checkpoint is in its life cycle. */
public enum SeasonalReconciliationCheckpointStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SeasonalReconciliationCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
