package com.acme.finance.closeops.reconciliation.reconciliationgroup;

/** Where a scheduled reconciliation estimate is in its life cycle. */
public enum ScheduledReconciliationEstimateStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScheduledReconciliationEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
