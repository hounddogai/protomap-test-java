package com.acme.finance.revrec.deferral.review;

/** Where a tiered deferral rollup is in its life cycle. */
public enum TieredDeferralRollupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    TieredDeferralRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
