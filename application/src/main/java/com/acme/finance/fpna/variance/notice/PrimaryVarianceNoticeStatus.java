package com.acme.finance.fpna.variance.notice;

/** Where a primary variance notice is in its life cycle. */
public enum PrimaryVarianceNoticeStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PrimaryVarianceNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
