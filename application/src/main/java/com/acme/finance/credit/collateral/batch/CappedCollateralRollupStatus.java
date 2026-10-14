package com.acme.finance.credit.collateral.batch;

/** Where a capped collateral rollup is in its life cycle. */
public enum CappedCollateralRollupStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CappedCollateralRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
