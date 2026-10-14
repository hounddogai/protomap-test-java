package com.acme.finance.credit.collateral.segment;

/** Where a batched collateral segment is in its life cycle. */
public enum BatchedCollateralSegmentStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    BatchedCollateralSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
