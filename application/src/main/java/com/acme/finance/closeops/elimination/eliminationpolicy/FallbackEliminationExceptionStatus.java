package com.acme.finance.closeops.elimination.eliminationpolicy;

/** Where a fallback elimination exception is in its life cycle. */
public enum FallbackEliminationExceptionStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    FallbackEliminationExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
