package com.acme.finance.spendctl.spendlimit.exception;

/** Where a spend limit audit is in its life cycle. */
public enum SpendLimitAuditStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SpendLimitAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
