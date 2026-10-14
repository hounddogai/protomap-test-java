package com.acme.finance.credit.collateral.threshold;

/** Where a pending collateral metric is in its life cycle. */
public enum PendingCollateralMetricStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PendingCollateralMetricStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
