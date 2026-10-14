package com.acme.finance.credit.creditline.milestone;

/** Where a pending credit line snapshot is in its life cycle. */
public enum PendingCreditLineSnapshotStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PendingCreditLineSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
