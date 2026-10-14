package com.acme.finance.investor.fund.claim;

/** Where a fund claim is in its life cycle. */
public enum FundClaimStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    FundClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
