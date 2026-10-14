package com.acme.finance.investor.fund.variance;

/** Where a regional fund claim is in its life cycle. */
public enum RegionalFundClaimStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RegionalFundClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
