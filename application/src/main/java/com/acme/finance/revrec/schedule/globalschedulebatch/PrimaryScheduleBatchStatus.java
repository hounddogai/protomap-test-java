package com.acme.finance.revrec.schedule.globalschedulebatch;

/** Where a primary schedule batch is in its life cycle. */
public enum PrimaryScheduleBatchStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PrimaryScheduleBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
