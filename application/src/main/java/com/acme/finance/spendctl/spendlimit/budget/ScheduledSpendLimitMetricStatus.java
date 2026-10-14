package com.acme.finance.spendctl.spendlimit.budget;

/** Where a scheduled spend limit metric is in its life cycle. */
public enum ScheduledSpendLimitMetricStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ScheduledSpendLimitMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
