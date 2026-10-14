package com.acme.finance.credit.collateral.batch;

/** Where a scheduled collateral notice is in its life cycle. */
public enum ScheduledCollateralNoticeStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ScheduledCollateralNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
