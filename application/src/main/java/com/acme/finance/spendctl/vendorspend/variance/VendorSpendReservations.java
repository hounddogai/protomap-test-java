package com.acme.finance.spendctl.vendorspend.variance;

public final class VendorSpendReservations {
    private VendorSpendReservations() {}

    /** Starts a vendor spend reservation in status new. */
    public static VendorSpendReservation newVendorSpendReservation(String code, String label) {
        return new VendorSpendReservation(code, label, "", 0, "", 0, VendorSpendReservationStatus.NEW);
    }
}
