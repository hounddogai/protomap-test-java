package com.acme.finance.spendctl.spendlimit.target;

/** Where a spend limit entry is in its life cycle. */
public enum SpendLimitEntryStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SpendLimitEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
