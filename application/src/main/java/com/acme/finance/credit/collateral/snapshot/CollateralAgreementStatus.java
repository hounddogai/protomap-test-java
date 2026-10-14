package com.acme.finance.credit.collateral.snapshot;

/** Where a collateral agreement is in its life cycle. */
public enum CollateralAgreementStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    CollateralAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
