package com.acme.finance.spendctl.spendlimit.proposal;

/** Where a primary spend limit target is in its life cycle. */
public enum PrimarySpendLimitTargetStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    PrimarySpendLimitTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
