package com.acme.finance.spendctl.spendlimit.overrideitem;

/** Where a manual spend limit preference is in its life cycle. */
public enum ManualSpendLimitPreferenceStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ManualSpendLimitPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
