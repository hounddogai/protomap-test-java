package com.acme.finance.cashmgmt.cashposition.agreement;

/** Where a cash position reservation is in its life cycle. */
public enum CashPositionReservationStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CashPositionReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
