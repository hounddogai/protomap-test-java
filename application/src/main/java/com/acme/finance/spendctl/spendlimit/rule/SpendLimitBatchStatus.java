package com.acme.finance.spendctl.spendlimit.rule;

/** Where a spend limit batch is in its life cycle. */
public enum SpendLimitBatchStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SpendLimitBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
