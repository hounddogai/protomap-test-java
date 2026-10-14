package com.acme.finance.spendctl.vendorspend.plan;

public final class LenientVendorSpendReservations {
    private LenientVendorSpendReservations() {}

    /** Starts a lenient vendor spend reservation in status proposed. */
    public static LenientVendorSpendReservation newLenientVendorSpendReservation(String code, String label) {
        return new LenientVendorSpendReservation(
                code,
                label,
                0.0,
                0,
                "",
                0,
                "",
                0.0,
                LenientVendorSpendReservationStatus.PROPOSED);
    }
}
