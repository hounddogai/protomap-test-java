package com.acme.finance.credit.collateral.digest;

/** Where a collateral digest is in its life cycle. */
public enum CollateralDigestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CollateralDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
