package com.acme.finance.spendctl.spendlimit.window;

/** Where a spend limit window is in its life cycle. */
public enum SpendLimitWindowStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SpendLimitWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
