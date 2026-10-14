package com.acme.finance.closeops.periodclose.variance;

/** Where a tiered period close audit is in its life cycle. */
public enum TieredPeriodCloseAuditStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredPeriodCloseAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
