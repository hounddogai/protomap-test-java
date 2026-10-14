package com.acme.finance.credit.collateral.claim;

/** Where a strict collateral target is in its life cycle. */
public enum StrictCollateralTargetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    StrictCollateralTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
