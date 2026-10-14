package com.acme.finance.spendctl.spendlimit.limitpreference;

/** Where a default spend limit preference is in its life cycle. */
public enum DefaultSpendLimitPreferenceStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    DefaultSpendLimitPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
