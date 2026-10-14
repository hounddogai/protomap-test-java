package com.acme.finance.spendctl.spendlimit.notice;

/** Where a rolling spend limit preference is in its life cycle. */
public enum RollingSpendLimitPreferenceStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RollingSpendLimitPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
