package com.acme.finance.closeops.elimination.variance;

/** Where a pending elimination exception is in its life cycle. */
public enum PendingEliminationExceptionStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PendingEliminationExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
