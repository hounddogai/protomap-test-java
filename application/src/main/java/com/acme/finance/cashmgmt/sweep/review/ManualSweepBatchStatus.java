package com.acme.finance.cashmgmt.sweep.review;

/** Where a manual sweep batch is in its life cycle. */
public enum ManualSweepBatchStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    ManualSweepBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
