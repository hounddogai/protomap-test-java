package com.acme.finance.credit.collateral.batch;

/** Where a manual collateral segment is in its life cycle. */
public enum ManualCollateralSegmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    ManualCollateralSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
