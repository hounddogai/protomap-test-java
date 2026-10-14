package com.acme.finance.credit.collateral.collateralcycle;

/** Where a collateral reservation is in its life cycle. */
public enum CollateralReservationStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CollateralReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
