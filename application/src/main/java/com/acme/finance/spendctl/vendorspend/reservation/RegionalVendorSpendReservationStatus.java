package com.acme.finance.spendctl.vendorspend.reservation;

/** Where a regional vendor spend reservation is in its life cycle. */
public enum RegionalVendorSpendReservationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RegionalVendorSpendReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
