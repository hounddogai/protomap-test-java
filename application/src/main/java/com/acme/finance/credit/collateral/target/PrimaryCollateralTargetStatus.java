package com.acme.finance.credit.collateral.target;

/** Where a primary collateral target is in its life cycle. */
public enum PrimaryCollateralTargetStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    PrimaryCollateralTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
