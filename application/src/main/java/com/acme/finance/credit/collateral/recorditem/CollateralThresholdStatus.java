package com.acme.finance.credit.collateral.recorditem;

/** Where a collateral threshold is in its life cycle. */
public enum CollateralThresholdStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CollateralThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
