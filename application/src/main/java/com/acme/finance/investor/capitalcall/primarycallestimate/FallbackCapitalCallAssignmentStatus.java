package com.acme.finance.investor.capitalcall.primarycallestimate;

/** Where a fallback capital call assignment is in its life cycle. */
public enum FallbackCapitalCallAssignmentStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    FallbackCapitalCallAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
