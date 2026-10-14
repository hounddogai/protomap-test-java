package com.acme.finance.credit.collateral.collateralthreshold;

/** Where a batched collateral baseline is in its life cycle. */
public enum BatchedCollateralBaselineStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    BatchedCollateralBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
