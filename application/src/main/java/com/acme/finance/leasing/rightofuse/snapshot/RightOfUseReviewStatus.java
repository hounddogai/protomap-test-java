package com.acme.finance.leasing.rightofuse.snapshot;

/** Where a right of use review is in its life cycle. */
public enum RightOfUseReviewStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RightOfUseReviewStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
