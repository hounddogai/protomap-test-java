package com.acme.finance.spendctl.spendlimit.estimate;

/** Where a spend limit quota is in its life cycle. */
public enum SpendLimitQuotaStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SpendLimitQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
