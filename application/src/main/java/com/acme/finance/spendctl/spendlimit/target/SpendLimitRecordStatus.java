package com.acme.finance.spendctl.spendlimit.target;

/** Where a spend limit record is in its life cycle. */
public enum SpendLimitRecordStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SpendLimitRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
