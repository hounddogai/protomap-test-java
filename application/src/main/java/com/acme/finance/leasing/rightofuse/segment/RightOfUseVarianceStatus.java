package com.acme.finance.leasing.rightofuse.segment;

/** Where a right of use variance is in its life cycle. */
public enum RightOfUseVarianceStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RightOfUseVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
