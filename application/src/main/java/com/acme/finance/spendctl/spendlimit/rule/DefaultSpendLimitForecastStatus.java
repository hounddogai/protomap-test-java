package com.acme.finance.spendctl.spendlimit.rule;

/** Where a default spend limit forecast is in its life cycle. */
public enum DefaultSpendLimitForecastStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    DefaultSpendLimitForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
