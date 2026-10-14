package com.acme.finance.credit.collateral.target;

/** Where a collateral batch is in its life cycle. */
public enum CollateralBatchStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CollateralBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
