package com.acme.finance.fpna.variance.recorditem;

/** Where a variance profile is in its life cycle. */
public enum VarianceProfileStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    VarianceProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
