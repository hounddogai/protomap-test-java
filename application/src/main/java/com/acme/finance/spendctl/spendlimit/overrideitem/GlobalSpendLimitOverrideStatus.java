package com.acme.finance.spendctl.spendlimit.overrideitem;

/** Where a global spend limit override is in its life cycle. */
public enum GlobalSpendLimitOverrideStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    GlobalSpendLimitOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
