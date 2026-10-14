package com.acme.finance.spendctl.spendlimit.overrideitem;

/** Where a lenient spend limit forecast is in its life cycle. */
public enum LenientSpendLimitForecastStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    LenientSpendLimitForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
