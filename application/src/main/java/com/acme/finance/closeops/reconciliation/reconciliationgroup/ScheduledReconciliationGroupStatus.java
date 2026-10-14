package com.acme.finance.closeops.reconciliation.reconciliationgroup;

/** Where a scheduled reconciliation group is in its life cycle. */
public enum ScheduledReconciliationGroupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScheduledReconciliationGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
