package com.acme.finance.leasing.rightofuse.useplan;

/** Where a batched right of use tier is in its life cycle. */
public enum BatchedRightOfUseTierStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    BatchedRightOfUseTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
