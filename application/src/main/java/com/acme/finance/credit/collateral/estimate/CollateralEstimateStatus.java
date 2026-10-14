package com.acme.finance.credit.collateral.estimate;

/** Where a collateral estimate is in its life cycle. */
public enum CollateralEstimateStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CollateralEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
