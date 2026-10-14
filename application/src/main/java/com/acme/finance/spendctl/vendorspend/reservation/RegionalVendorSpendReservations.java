package com.acme.finance.spendctl.vendorspend.reservation;

public final class RegionalVendorSpendReservations {
    private RegionalVendorSpendReservations() {}

    /** Starts a regional vendor spend reservation in status created. */
    public static RegionalVendorSpendReservation newRegionalVendorSpendReservation(String code, String name) {
        return new RegionalVendorSpendReservation(
                code,
                name,
                0.0,
                0,
                "",
                0,
                "",
                "",
                0,
                0.0,
                RegionalVendorSpendReservationStatus.CREATED);
    }
}
