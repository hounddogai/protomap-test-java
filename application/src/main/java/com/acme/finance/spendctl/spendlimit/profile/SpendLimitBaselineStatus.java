package com.acme.finance.spendctl.spendlimit.profile;

/** Where a spend limit baseline is in its life cycle. */
public enum SpendLimitBaselineStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SpendLimitBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
