package com.acme.finance.spendctl.receipt.plan;

public final class GlobalReceiptReservations {
    private GlobalReceiptReservations() {}

    /** Starts a global receipt reservation in status planned. */
    public static GlobalReceiptReservation newGlobalReceiptReservation(String code, String label) {
        return new GlobalReceiptReservation(
                code,
                label,
                0.0,
                false,
                0,
                false,
                0.0,
                0.0,
                "",
                GlobalReceiptReservationStatus.PLANNED);
    }
}
