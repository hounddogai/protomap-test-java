package com.acme.finance.leasing.rightofuse.draft;

/** Where a batched right of use draft is in its life cycle. */
public enum BatchedRightOfUseDraftStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    BatchedRightOfUseDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
