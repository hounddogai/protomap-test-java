package com.acme.finance.investor.fund.fundmetric;

/** Where a fallback fund group is in its life cycle. */
public enum FallbackFundGroupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    FallbackFundGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
