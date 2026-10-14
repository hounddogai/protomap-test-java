package com.acme.finance.closeops.periodclose.claim;

/** Where a period close allocation is in its life cycle. */
public enum PeriodCloseAllocationStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PeriodCloseAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
