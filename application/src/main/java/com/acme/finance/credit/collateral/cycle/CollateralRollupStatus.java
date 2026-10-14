package com.acme.finance.credit.collateral.cycle;

/** Where a collateral rollup is in its life cycle. */
public enum CollateralRollupStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CollateralRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
