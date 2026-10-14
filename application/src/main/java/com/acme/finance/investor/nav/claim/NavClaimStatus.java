package com.acme.finance.investor.nav.claim;

/** Where a nav claim is in its life cycle. */
public enum NavClaimStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    NavClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
