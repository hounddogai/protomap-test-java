package com.acme.finance.closeops.periodclose.window;

/** Where a period close audit is in its life cycle. */
public enum PeriodCloseAuditStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PeriodCloseAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
