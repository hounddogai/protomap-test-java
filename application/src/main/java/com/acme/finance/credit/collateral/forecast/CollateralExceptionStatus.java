package com.acme.finance.credit.collateral.forecast;

/** Where a collateral exception is in its life cycle. */
public enum CollateralExceptionStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CollateralExceptionStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
