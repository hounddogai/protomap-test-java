package com.acme.finance.closeops.periodclose.summary;

/** Where a capped period close audit is in its life cycle. */
public enum CappedPeriodCloseAuditStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CappedPeriodCloseAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
