package com.acme.finance.spendctl.spendlimit.request;

/** Where a spend limit bundle is in its life cycle. */
public enum SpendLimitBundleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SpendLimitBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
