package com.acme.finance.investor.distribution.claim;

/** Where a distribution claim is in its life cycle. */
public enum DistributionClaimStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DistributionClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
