package com.acme.finance.credit.collateral.bundle;

/** Where a primary collateral metric is in its life cycle. */
public enum PrimaryCollateralMetricStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PrimaryCollateralMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
