package com.acme.finance.investor.capitalcall.calltier;

/** Where a capped capital call tier is in its life cycle. */
public enum CappedCapitalCallTierStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CappedCapitalCallTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
