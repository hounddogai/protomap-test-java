package com.acme.finance.spendctl.spendlimit.budget;

/** Where a global spend limit metric is in its life cycle. */
public enum GlobalSpendLimitMetricStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    GlobalSpendLimitMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
