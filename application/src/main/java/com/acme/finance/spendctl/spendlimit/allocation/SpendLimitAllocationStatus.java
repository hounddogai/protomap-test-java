package com.acme.finance.spendctl.spendlimit.allocation;

/** Where a spend limit allocation is in its life cycle. */
public enum SpendLimitAllocationStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    SpendLimitAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
