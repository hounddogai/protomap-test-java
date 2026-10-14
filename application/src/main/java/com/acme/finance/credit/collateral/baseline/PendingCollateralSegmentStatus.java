package com.acme.finance.credit.collateral.baseline;

/** Where a pending collateral segment is in its life cycle. */
public enum PendingCollateralSegmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingCollateralSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
