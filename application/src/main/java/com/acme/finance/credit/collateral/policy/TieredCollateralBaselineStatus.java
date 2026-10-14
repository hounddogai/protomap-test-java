package com.acme.finance.credit.collateral.policy;

/** Where a tiered collateral baseline is in its life cycle. */
public enum TieredCollateralBaselineStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    TieredCollateralBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
