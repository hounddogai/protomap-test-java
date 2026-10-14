package com.acme.finance.credit.collateral.assignment;

/** Where a collateral assignment is in its life cycle. */
public enum CollateralAssignmentStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    CollateralAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
