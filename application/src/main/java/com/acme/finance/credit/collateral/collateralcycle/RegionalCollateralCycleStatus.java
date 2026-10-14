package com.acme.finance.credit.collateral.collateralcycle;

/** Where a regional collateral cycle is in its life cycle. */
public enum RegionalCollateralCycleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    RegionalCollateralCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
